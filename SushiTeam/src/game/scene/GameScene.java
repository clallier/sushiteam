package game.scene;

import java.util.ArrayList;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.InputController.InputType;
import engine.SimulationController;
import engine.behavior.ButtonsGUI;
import engine.behavior.FollowCam;
import engine.behavior.TouchpadGUI;
import engine.defines.EngineValues;
import engine.entity.Entity;
import engine.gui.PlayerControlInfo;
import engine.gui.VolumeWidget;
import engine.input.InputData;
import engine.scene.Scene;
import engine.trigger.PositionTrigger.Target;
import game.PlayerScore;
import game.behavior.tags.KO;
import game.constants.Constants;
import game.entity.SimulationMap;
import game.entity.SushiHero;
import game.entity.WaveController;
import game.gui.SushiGUI;
import game.levels.GameLevel;
import game.levels.Scenario;
import game.trigger.MapExit;

public class GameScene extends Scene{

	protected GameLevel mCurrentLevel;
	private WaveController waves;
	private MapExit exit;
	private FollowCam cam;
	private ArrayList<Entity> lastLvl;
	
	public GameScene(SimulationController c) {
		super(c);
	}

	@Override
	public void onStart(Vector2 pos) {
		
		initLvl();
		initPlayers();

		cam = (FollowCam)getSim().getPlayers().get(0).createBehavior(new FollowCam(
				getSim().WORLD_W * EngineValues.bodyScale,
				getSim().WORLD_H * EngineValues.bodyScale));

		getSim().createEntity(new SushiGUI(), 0, 0);
		initGUI();
	}

	private void initLvl() {
		mCurrentLevel = Scenario.getNext();
		// use the Game level to init the SimulationMap 
		getSim().registerEntity(new SimulationMap(mCurrentLevel.getMap()), new Vector2());

		// use the Game level to generate waves 
		if(Constants.wavesActive){
			waves = (WaveController) getSim().registerEntity(new WaveController(mCurrentLevel), new Vector2());
		}
		initTriggers();		
	}

	private void initTriggers() {
		exit = new MapExit(getSim(),this, new Vector2(getSim().WORLD_W,getSim().WORLD_H/2),Target.ALLY);
	}
	
	public void nextLvl(){
		pos.add(new Vector2(getSim().WORLD_W,0));
		lastLvl = registered;
		registered = new ArrayList<Entity>();
		initLvl();
		cam.startTransition(pos, new Runnable() {
			
			@Override
			public void run() {
				for (Entity e : lastLvl) {
					e.destroy();
				}
			}
		});
	}
	
	private void initPlayers() {
		Array<PlayerControlInfo> infos = getSim().getInputsInfo();
		if(infos == null){
			getSim().createPlayer(new SushiHero(false,true), new Vector2(
					getSim().WORLD_W / 2, 
					getSim().WORLD_H / 2),
					new InputData(0, InputType.Keyboard));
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
	}

	private void initGUI() {
		if(SimulationController.isMobileDevice()){
			SushiHero h = (SushiHero) getSim().getPlayers().get(0);
			h.createBehavior(new TouchpadGUI(h));
			h.createBehavior(new ButtonsGUI(h));
		} else 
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
		exit.update(); //TODO Deplacer dans simc

		for (Entity e : getSim().getPlayers()) { 
			if(!e.hasBehaviour(KO.class)){
				return;
			}
		}
		PlayerScore score = new PlayerScore();
		score.lvl = waves.getId();
		score.score = (int) waves.gameScore;
		score.time = (int) waves.time;
		score.maxComboTime = (int) waves.timeAtMax;
		GlobalVariables.score = score;
		getSim().switchScene("Score", true);
		
	}

}
