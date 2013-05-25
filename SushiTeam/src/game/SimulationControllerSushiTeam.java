package game;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.Array;

import engine.ContactListenerImpl;
import engine.Entity;
import engine.InputController.InputType;
import engine.SimulationController;
import engine.message.SoundMessage;
import engine.message.SoundMessage.Order;
import game.behavior.ButtonsGUI;
import game.behavior.FollowCam;
import game.behavior.TouchpadGUI;
import game.behavior.tags.KO;
import game.entity.Boss;
import game.entity.ControlConfigurator;
import game.entity.GUI;
import game.entity.Hero;
import game.entity.Mob;
import game.entity.ScoreScreen;
import game.entity.SimulationMap;
import game.entity.WaveController;
import game.genetics.MoveGene;
import game.gui.ControlGUI.InputData;
import game.gui.PlayerControlInfo;
import game.state.RandomMotion;


public class SimulationControllerSushiTeam extends SimulationController {
	private WaveController waves;
	private Array<PlayerControlInfo> infos = null;
	private ILeaderboard board;

	public SimulationControllerSushiTeam(ILeaderboard l){
		this.board = l;
		board.init(this);
	}

	@Override
	public void init(String file) {
		PolygonShape s = new PolygonShape();
		s.setAsBox(0.1f, 0.1f); 
		long seed = s.toString().hashCode(); //seed is the address of the shape :D
		System.out.println(seed);
		MathUtils.random.setSeed(seed);
		Constants.load();
		Anims.load(mSimulationRenderer.mAssets);
		Models.load(mSimulationRenderer.mAssets);

		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		if(Constants.ScoreDebug){
			buildScoreScreen(0);
		}else{
			if(Constants.showGUIScreen){
				createControlScreen();
			}else{
				createGameScreen(null);
			}
		}
		mSimulationRenderer.setCamPos(Constants.worldw*10/2,Constants.worldh*10/2);

	}

	private boolean score = false;
	private boolean launched = false;
	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(!launched)
			return;
		for (Entity e : getPlayers()) {
			if(!e.hasBehaviour(KO.class)){
				return;
			}
		}
		if(waves == null)
			return;
		if(!score){
			score = true;
			float s = waves.gameScore;
			clearGameScreen();
			buildScoreScreen(s);
		}
	}

	private void buildScoreScreen(float s) {
		Constants.viewporth = (int) (Constants.screenh);
		Constants.viewportw = (int) (Constants.screenw);
		mSimulationRenderer.setCamViewport(Constants.viewportw, Constants.viewporth); //TODO temporary for gui scaling, need to find how not to scale gui! 

		board.getLeaderboard("test");
		createEntity(new ScoreScreen(s),0,0);
	}

	private void clearGameScreen() {
		getPlayers().clear();
		for (Entity e : mEntities.values()) {
			removeEntity(e.getId());
		}
		if(waves != null)
			waves.dispose();
	}

	public void createControlScreen() {
		// affichage infos
		createEntity(new ControlConfigurator(), 0, 0);
	}

	public void createGameScreen(Array<PlayerControlInfo> infos){
		Constants.viewporth = (int) (Constants.worldh*Constants.bodyScale);
		Constants.viewportw = (int) ((Constants.worldw)*Constants.bodyScale);
		mSimulationRenderer.setCamViewport(Constants.viewportw, Constants.viewporth); //TODO temporary for gui scaling, need to find how not to scale gui! 
		launched = true;
		this.infos = infos;
		// mapfe
		createEntity(new SimulationMap(), 0, 0);

		if(infos == null){
			createPlayer(new Hero(), Constants.worldw/2, Constants.worldh/2,
					new InputData(0, InputType.Keyboard));
		}else{
			for (PlayerControlInfo info : infos) {
				InputData d = info.getData();
				if(d != null)
					createPlayer(new Hero(), Constants.worldw/2, Constants.worldh/2, d);
			}
		}
		getPlayers().get(0).createBehavior(new FollowCam());
		Entity gui = createEntity(new GUI(), 0, 0);
		if(Gdx.app.getType()==ApplicationType.Android){
			gui.createBehavior(new TouchpadGUI((Hero) getPlayers().get(0)));
			gui.createBehavior(new ButtonsGUI((Hero) getPlayers().get(0)));
		}
		if(Constants.wavesActive){
			waves = (WaveController) createEntity(new WaveController(), 0, 0);
		}
		if(Constants.mobDebug){
			Mob m = (Mob) createEntity(new Mob(), 10, 10);
			m.initFsm(new MoveGene(new RandomMotion(),0), null);
			m.setValues(waves, 5, 70, 70);
		}
		if(Constants.bossDebug){
			Boss b = (Boss) createEntity(new Boss(), 10, 10);
			b.initFsm(new MoveGene(new RandomMotion(),0), null);
			b.setValues(waves, 5, 70, 70);
		}
		sendMessage(new SoundMessage(Sounds.theme, -1, true, false, Order.play));
	}

	@Override
	public void resize(int width, int height) {
		super.resize(width, height);
	}

	@Override
	public void dispose() {
		super.dispose();
		if(waves != null)
			waves.dispose();
	}

	public void restart() {
		createGameScreen(infos);
		score = false;
	}

	public ILeaderboard getBoard() {
		return board;
	}



	public void setBoard(ILeaderboard board) {
		this.board = board;
	}



}
