package game;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.Array;

import engine.ContactListenerImpl;
import engine.ILeaderboard;
import engine.InputController.InputType;
import engine.SimulationController;
import engine.defines.EngineValues;
import engine.entity.Entity;
import game.behavior.ButtonsGUI;
import game.behavior.FollowCam;
import game.behavior.TouchpadGUI;
import game.behavior.skill.FireWeapon;
import game.behavior.tags.KO;
import game.behavior.weapon.MobSuicide;
import game.behavior.weapon.Weapon;
import game.entity.Boss;
import game.entity.ControlConfigurator;
import game.entity.GUI;
import game.entity.Hero;
import game.entity.Mob;
import game.entity.ScoreScreen;
import game.entity.SimulationMap;
import game.entity.WaveController;
import game.entity.boxes.ConsoBox;
import game.factory.WeaponFactory;
import game.genetics.MoveGene;
import game.gui.ControlGUI.InputData;
import game.gui.IntroScreen;
import game.gui.PlayerControlInfo;
import game.gui.VolumeWidget;
import game.state.RandomMotion;


public class SimulationControllerSushiTeam extends SimulationController {
	private WaveController waves;
	private Array<PlayerControlInfo> infos = null;
	private ILeaderboard board;

	public SimulationControllerSushiTeam(ILeaderboard l){
		this.board = l;
	}
	
	


	@Override
	public void init(String file) {
		getSimulationRenderer().setCamViewport(EngineValues.viewportW, EngineValues.viewportH); 

//		try {
//			printKeysToFile("KeyNames.java");
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
		PolygonShape s = new PolygonShape();
		s.setAsBox(0.1f, 0.1f); 
		long seed = s.toString().hashCode(); //seed is the address of the shape :D
		System.out.println(seed);
		MathUtils.random.setSeed(seed);
		Constants.load();
		Anims.load(mSimulationRenderer.mAssets);
		Models.load(mSimulationRenderer.mAssets);
		board.init(this);
		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		if(Constants.ScoreDebug){
			buildScoreScreen(0,0,0,0);
		}else{
			if(Constants.showGUIScreen){
				showIntro();
			}else{
				createGameScreen(null);
			}
		}
		getSimulationRenderer().setCamPos(Constants.worldw*10/2,Constants.worldh*10/2);

	}

	private void showIntro() {
		clearGameScreen();
		createEntity(new VolumeWidget(), 0,0);
		createEntity(new IntroScreen(), new Vector2());
	}

	private boolean score = false;
	private boolean launched = false;
	public boolean p = false;
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(Gdx.input.isKeyPressed(Keys.TAB) && Constants.cheatEnabled ){
			if(!p){
				p = true;
				Constants.box2DDebug = !Constants.box2DDebug;
			}
		}else
			p = false;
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
			float t = waves.time/1000f;
			float maxT = waves.timeAtMax/1000f;
			int w = waves.getWaveId();
			clearGameScreen();
			buildScoreScreen(s,w,t,maxT);
		}
	}

	private void buildScoreScreen(float s, int w,float t, float maxT) {
		board.getLeaderboard(Constants.leaderBoardName);
		createEntity(new ScoreScreen(s,w,(int)t,(int)maxT),0,0);
	}

	private void clearGameScreen() {
		getPlayers().clear();
		for (Entity e : mEntities.values()) {
			e.destroy();
		}
		for (Entity e : mParticules.values()) {
			e.destroy();
		}
		if(waves != null)
			waves.dispose();
	}

	public void createControlScreen() {
		clearGameScreen();
		createEntity(new VolumeWidget(), 0,0);
		createEntity(new ControlConfigurator(), 0, 0);
	}

	public void createGameScreen(Array<PlayerControlInfo> infos){
		clearGameScreen();
		
		launched = true;
		this.infos = infos;
		// mapfe
		createEntity(new SimulationMap(), 0, 0);
		createEntity(new VolumeWidget(), 0,0);
		if(infos == null){
			createPlayer(new Hero(true,false), Constants.worldw/2, Constants.worldh/2,
					new InputData(0, InputType.Keyboard));
		}else{
			for (PlayerControlInfo info : infos) {
				InputData d = info.getData();
				if(d != null)
					createPlayer(new Hero(d.mouseRot,d.lockRot), Constants.worldw/2, Constants.worldh/2, d);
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
			FireWeapon f = (FireWeapon) new FireWeapon();
			m.createBehavior(f);
			m.createBehavior(new MobSuicide());
//			Weapon w = (Weapon) m.createBehavior(new Spit());
//			f.setCooldown(10000);
//			f.setExecTime(100);
//			f.setweapon(w);
			//m.createBehavior(new HasteAura());

			m.initFsm(new MoveGene(new RandomMotion(m),0), null,0);
			m.setValues(waves, 5, 70, 70);
			m.setFovRadius(5);
			
			ConsoBox b = (ConsoBox) createEntity(new ConsoBox(), 5, 5);
			b.setWeapon((Weapon) b.createBehavior(WeaponFactory.createRandomConso()));
		}
		if(Constants.bossDebug){
			Boss b = (Boss) createEntity(new Boss(1), 10, 10);
			b.initFsm(new MoveGene(new RandomMotion(b),0), null,15);
			b.setValues(waves, 5, 70, 70);
		}
		//sendMessage(new SoundMessage(Sounds.theme, -1, true, false, Order.play));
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
