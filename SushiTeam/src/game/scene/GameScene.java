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
import game.SushiController;
import game.behavior.tags.KO;
import game.constants.Constants;
import game.entity.SimulationMap;
import game.entity.SushiHero;
import game.entity.WaveController;
import game.gui.SushiGUI;
import game.levels.GameLevel;
import game.levels.Scenario;

public class GameScene extends Scene{

	protected GameLevel mCurrentLevel;
	private WaveController waves;

	public GameScene(SimulationController c) {
		super(c);
	}

	@Override
	public void onStart() {
		
		mCurrentLevel = Scenario.getNext();
		// use the Game level to init the SimulationMap 
		registerEntity(new SimulationMap(mCurrentLevel.getMap()), new Vector2());
				

		initPlayers();

		getSim().getPlayers().get(0).createBehavior(new FollowCam(
				SushiController.TILE_SIZE * EngineValues.bodyScale,
				SushiController.TILE_SIZE * EngineValues.bodyScale));

		registerEntity(new SushiGUI(), new Vector2());
		
		// use the Game level to generate waves 
		if(Constants.wavesActive){
			waves = (WaveController) registerEntity(new WaveController(mCurrentLevel), new Vector2());
		}
		
		initGUI();
	}

	private void initPlayers() {
		Array<PlayerControlInfo> infos = getSim().getInputsInfo();
		if(infos == null){
			registerPlayer(new SushiHero(false,true), new Vector2(
					SushiController.TILE_SIZE / 2, 
					SushiController.TILE_SIZE / 2),
					new InputData(0, InputType.Keyboard));
		}else{
			for (PlayerControlInfo info : infos) {
				InputData d = info.getData();
				if(d != null)
					registerPlayer(new SushiHero(d.mouseRot,d.lockRot), 
							new Vector2(
									SushiController.TILE_SIZE / 2, 
									SushiController.TILE_SIZE / 2), d);
			}
		}			
	}

	private void initGUI() {
		if(SimulationController.isMobileDevice()){
			SushiHero h = (SushiHero) getSim().getPlayers().get(0);
			h.createBehavior(new TouchpadGUI(h));
			h.createBehavior(new ButtonsGUI(h));
		} else 
			registerEntity(new VolumeWidget(), new Vector2());		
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
