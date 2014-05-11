package game.scene;


import java.util.ArrayList;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.InputController.InputType;
import engine.SimulationController;
import engine.Trigger;
import engine.behavior.FollowCam;
import engine.defines.EngineValues;
import engine.defines.EngineValues.lang;
import engine.entity.Entity;
import engine.gui.PlayerControlInfo;
import engine.gui.VolumeWidget;
import engine.input.InputData;
import engine.scene.Scene;
import engine.trigger.ConditionTrigger;
import game.behavior.HeatActor;
import game.behavior.InertiaMoveController;
import game.behavior.ScriptedMoveController;
import game.behavior.ScriptedMoveController.Move;
import game.constants.Constants;
import game.constants.Constants.Condition;
import game.constants.Constants.LightColor;
import game.entity.SimulationMap;
import game.entity.SushiHero;
import game.entity.WaveController;
import game.factory.WaveConditionFactory;
import game.gui.SushiGUI;
import game.levels.GameLevel;
import game.levels.Scenario;
import game.message.EndOfLevel;

public class GameScene extends Scene {

	protected GameLevel mCurrentLevel,mNextLevel;
	public WaveController waves;
	private FollowCam cam;
	private ArrayList<Entity> lastLvl = new ArrayList<Entity>();
	private ArrayList<Trigger> lastTriggers = new ArrayList<Trigger>();


	public GameScene(SimulationController c) {
		super(c);
	}

	@Override
	public void onStart(Vector2 pos) {
		mNextLevel = Scenario.getNext();
		currentAmbient = LightColor.black;
		intensity = currentAmbient.i();
		initLvl();
		initPlayers();
		cam = (FollowCam)getSim().getPlayers().get(0).createBehavior(new FollowCam(
				0,0));
		cam.updateWorldSize();
		getSim().createEntity(new SushiGUI(), 0, 0);
		initGUI();
		waves.startWaves();
		transitionLightTo(mCurrentLevel.getLightColor(),.3f);
	}

	private void initLvl() {
		mCurrentLevel = mNextLevel;
		mNextLevel = Scenario.getNext();

		// use the Game level to init the SimulationMap
		getSim().registerEntity(new SimulationMap(mCurrentLevel.getMap(), mCurrentLevel.getEnvironment()), new Vector2());

		// use the Game level to generate waves 
		if(Constants.wavesActive){
			waves = (WaveController) getSim().registerEntity(new WaveController(mCurrentLevel, this), new Vector2());
		}

		initTriggers();
	}

	private void initTriggers() {
		// victory condition
		ConditionTrigger cdt = WaveConditionFactory.create(mCurrentLevel.getVictoryCondition(), mCurrentLevel, waves);
		lastTriggers.add(cdt);
		sim.createTrigger(cdt, 10, 1, -2);			

		//lose conditions
		for(Condition c : mCurrentLevel.getLoseConditions()) {
			cdt = WaveConditionFactory.create(c, mCurrentLevel, waves);
			lastTriggers.add(cdt);
			sim.createTrigger(cdt, 10, 1, -2);
		}
		
		for(Trigger t : mCurrentLevel.getTriggers()) {
			lastTriggers.add(t);
			sim.createTrigger(t, 10, 1, -2);
		}
	}

	public void nextLvl(GameLevel current){
		pos.add(new Vector2(getSim().WORLD_W,0));
		if(current == mCurrentLevel){
			for (Entity e : lastLvl) {
				e.destroy();
			}
			
			for (Trigger t : lastTriggers) {
				t.cancel();
				t = null;
			}
			lastTriggers.clear();
			
			
			

			lastLvl = registered;
			registered = new ArrayList<Entity>();
		}
		initLvl();
	}

	private void initPlayers() {
		Array<PlayerControlInfo> infos = getSim().getInputsInfo();
		if(infos == null){
			InputData in;

			// control debug 
			if (EngineValues.controlDebug) {
				EngineValues.language = lang.fr;
				in = new InputData(0, InputType.Keyboard);
				in.mouseRot = true;
				in.lockRot = false;	
			}

			// if mobile device => set controller to onscreen touchpad
			else if (SimulationController.isMobileDevice()) {
				in = new InputData(0, InputType.virtualPads);
				in.mouseRot = false;
				in.lockRot = true;
			} else { 
				in = new InputData(0, InputType.Keyboard);
			}

			getSim().createPlayer(new SushiHero(false,true), new Vector2(
					20,
					20)
					,in);
		}else{
			for (PlayerControlInfo info : infos) {
				InputData d = info.getData();
				if(d != null)
					getSim().createPlayer(new SushiHero(d.mouseRot,d.lockRot), 
							new Vector2(
									getSim().WORLD_W / 2, 
									getSim().WORLD_H / 2), d);
			}
		}


		// setTorchLights
		for(Entity e: getSim().getPlayers()) {
			SushiHero hero = (SushiHero)e;
			if(hero != null) hero.setTorchLight(mCurrentLevel.hasPlayerTorchlight()); 
		}

	}

	private void initGUI() {
		if(SimulationController.isMobileDevice() == false) 
			getSim().registerEntity(new VolumeWidget(), new Vector2());		
	}

	@Override
	public void onPause() {

	}

	@Override
	public void onResume() {

	}

	@Override
	public void onStop() {
		if(waves != null)
			waves.dispose();
		getSim().clearScreen();
	}

	@Override
	public void onUpdate(float dt) {
		updateLight(dt);
	}
	
	float timer = 0;
	private void updateLight(float dt) {
		timer += intensityChangeSpeed*dt;
		if(srcIntensity != targetIntensity && timer < 1 && timer > 0){
			intensity = Interpolation.exp10Out.apply(srcIntensity, targetIntensity,timer );
			// System.out.println(intensity);
			getSim().getSimulationRenderer().setGlobalIntensity(intensity);
		}
	}

	public FollowCam getCam() {
		return cam;
	}

	public GameLevel getCurrentLevel() {
		return mCurrentLevel;
	}

	public void endOflvl() {
		waves.drop(mCurrentLevel.levelReward());
		waves.setDone(true);
		getSim().sendMessage(new EndOfLevel());
		nextLvl(mCurrentLevel);
	}

	public float intensityChangeSpeed = .0005f;
	public float intensity = 1;
	public float srcIntensity = intensity;
	public float targetIntensity = intensity;
	public LightColor currentAmbient;

	public void transitionLightTo(LightColor c,float delayInSec){
		timer = -delayInSec;
		getSim().getSimulationRenderer().setGlobalLight(c);
		getSim().getSimulationRenderer().setGlobalIntensity(intensity);
		currentAmbient = c;
		targetIntensity = c.i();
		srcIntensity = intensity;
	}

	public void transitionToNext() {
		cam.updateWorldSize();
		for(Entity e: getSim().getPlayers()) {
			SushiHero hero = (SushiHero)e;
			if(hero != null) hero.setTorchLight(false); 
		}
		takePlayerControl();
		transitionLightTo(LightColor.black,.1f);
	}

	private void takePlayerControl() {
		Entity h = getSim().getPlayers().get(0);
		h.getBehaviours(InertiaMoveController.class).enabled = false;
		ScriptedMoveController m = (ScriptedMoveController) h.getBehaviours(ScriptedMoveController.class);
		m.enabled = true;
		m.addMove(Move.Right, 4000);
	}

	public void startLevel() {
		waves.startWaves();
		Entity h = getSim().getPlayers().get(0);
		h.getBehaviours(InertiaMoveController.class).enabled = true;
		h.getBehaviours(ScriptedMoveController.class).enabled = false;
		// player setup for the new map 
		for(Entity e: getSim().getPlayers()) {
			// add 
			sim.getMap().addActor((HeatActor) e);
			SushiHero hero = (SushiHero)e;
			if(hero != null) hero.setTorchLight(mCurrentLevel.hasPlayerTorchlight()); 
		}

	}

}
