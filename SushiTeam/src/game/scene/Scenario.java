package game.scene;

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
import game.PlayerScore;
import game.behavior.skill.FireWeapon;
import game.behavior.tags.KO;
import game.behavior.weapon.Weapon;
import game.constants.Constants;
import game.entity.Boss;
import game.entity.Mob;
import game.entity.SimulationMap;
import game.entity.SushiHero;
import game.entity.WaveController;
import game.entity.boxes.ConsoBox;
import game.factory.WeaponFactory;
import game.genetics.MoveGene;
import game.gui.SushiGUI;
import game.state.HeatmapMotion;
import game.state.RandomMotion;

public class Scenario extends Scene{

	private WaveController waves;

	public Scenario(SimulationController c) {
		super(c);
	}

	@Override
	public void onStart(Vector2 pos) {

		initPlayers();

		getSim().getPlayers().get(0).createBehavior(new FollowCam(Constants.worldw*EngineValues.bodyScale,Constants.worldh*EngineValues.bodyScale));

		registerEntity(new SushiGUI(),pos);
		registerEntity(new SimulationMap(),pos);

		if(Constants.wavesActive){
			waves = (WaveController) registerEntity(new WaveController(), pos);
		}
		if(Constants.mobDebug){
			Mob m = (Mob) registerEntity(new Mob(), new Vector2(10,10));
			FireWeapon f = (FireWeapon) new FireWeapon();
			m.createBehavior(f);

			m.initFsm(new MoveGene(new HeatmapMotion(m),0), null,0);
			m.setValues(waves, 5, 70, 70);
			m.setFovRadius(5);

			ConsoBox b = (ConsoBox) registerEntity(new ConsoBox(), new Vector2(5,5));
			b.setWeapon((Weapon) b.createBehavior(WeaponFactory.createRandomConso()));
		}
		if(Constants.bossDebug){
			Boss b = (Boss) registerEntity(new Boss(1), new Vector2(10,10));
			b.initFsm(new MoveGene(new RandomMotion(b),0), null,15);
			b.setValues(waves, 5, 70, 70);
		}

		initGUI();
		
		initTransitions();
	}

	private void initTransitions() {
		
	}

	private void initPlayers() {
		Array<PlayerControlInfo> infos = getSim().getInputsInfo();
		if(infos == null){
			registerPlayer(new SushiHero(false,true), new Vector2(Constants.worldw/2, Constants.worldh/2),
					new InputData(0, InputType.Keyboard));
		}else{
			for (PlayerControlInfo info : infos) {
				InputData d = info.getData();
				if(d != null)
					registerPlayer(new SushiHero(d.mouseRot,d.lockRot), new Vector2(Constants.worldw/2, Constants.worldh/2), d);
			}
		}			
	}

	private void initGUI() {
		if(SimulationController.isMobileDevice()){
			SushiHero h = (SushiHero) getSim().getPlayers().get(0);
			h.createBehavior(new TouchpadGUI(h));
			h.createBehavior(new ButtonsGUI(h));
		} else 
			registerEntity(new VolumeWidget(), pos);		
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
