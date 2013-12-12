package game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.Array;

import engine.ContactListenerImpl;
import engine.ILeaderboard;
import engine.InputController.InputType;
import engine.SimulationController;
import engine.ad.IActivityRequestHandler;
import engine.behavior.ButtonsGUI;
import engine.behavior.FollowCam;
import engine.behavior.TouchpadGUI;
import engine.defines.EngineValues;
import engine.entity.Entity;
import engine.gui.PlayerControlInfo;
import engine.gui.VolumeWidget;
import engine.input.InputData;
import game.behavior.HeatActor;
import game.behavior.skill.FireWeapon;
import game.behavior.tags.KO;
import game.behavior.weapon.Weapon;
import game.entity.ControlConfigurator;
import game.entity.ScoreScreen;
import game.entity.SimulationMap;
import game.entity.SushiHero;
import game.entity.WaveController;
import game.entity.boxes.ConsoBox;
import game.entity.mobs.Boss;
import game.entity.mobs.Mob;
import game.factory.WeaponFactory;
import game.genetics.MoveGene;
import game.gui.IntroScreen;
import game.gui.SushiGUI;
import game.levels.GameLevel;
import game.levels.Scenario;
import game.state.HeatmapMotion;
import game.state.RandomMotion;


public class SushiController extends SimulationController {
	public static final float TILE_SIZE = 1.6f;
	private WaveController waves;
	private boolean score = false;
	protected GameLevel mCurrentLevel;

	public SushiController(ILeaderboard l, IActivityRequestHandler requestHandler){
		super(requestHandler);
		this.board = l;
		mCurrentLevel = Scenario.getNext();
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

	public boolean p = false;

	@Override
	public void update(float dTime) {
		super.update(dTime);

		if(Gdx.input.isKeyPressed(Keys.TAB) && Constants.cheatEnabled ){
			if(!p){
				p = true;
				EngineValues.box2DDebug = !EngineValues.box2DDebug;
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
		board.getLeaderboard(board.leaderboardName()+"-"+Constants.nbPlayer);
		createEntity(new ScoreScreen(s,w,(int)t,(int)maxT),0,0);
		mRequestHandler.show(true);
	}

	@Override
	protected void clearGameScreen() {
		super.clearGameScreen();

		if(waves != null)
			waves.dispose();

		mRequestHandler.hide();
	}

	public void createControlScreen() {
		clearGameScreen();
		createEntity(new VolumeWidget(), 0,0);
		createEntity(new ControlConfigurator(), 0, 0);
	}

	@Override
	protected void createGameEntities(Array<PlayerControlInfo> infos) {

		if(infos == null){
			createPlayer(new SushiHero(false,true), Constants.worldw/2, Constants.worldh/2,
					new InputData(0, InputType.Keyboard));
		}else{
			for (PlayerControlInfo info : infos) {
				InputData d = info.getData();
				if(d != null)
					createPlayer(new SushiHero(d.mouseRot,d.lockRot), Constants.worldw/2, Constants.worldh/2, d);
			}
		}
		
		// TODO: should use the Game level to init the SimulationMap 
		createEntity(new SimulationMap(), 0, 0);

		getPlayers().get(0).createBehavior(new FollowCam(Constants.worldw*EngineValues.bodyScale,Constants.worldh*EngineValues.bodyScale));

		createEntity(new SushiGUI(), 0,0);

		// TODO: should use the Game level to set the victory condition
		// TODO: should use the Game level to init the WaveController
		if(Constants.wavesActive){
			waves = (WaveController) createEntity(new WaveController(), 0, 0);
		}
		if(Constants.mobDebug){
			Mob m = (Mob) createEntity(new Mob(), 10, 10);
			FireWeapon f = (FireWeapon) new FireWeapon();
			m.createBehavior(f);
			//m.createBehavior(new MobSuicide());

			m.initFsm(new MoveGene(new HeatmapMotion(m),0), null,0);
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
	}

	@Override
	protected void createGameGUI() {
		super.createGameGUI();
		if(isMobileDevice()){
			SushiHero h = (SushiHero) getPlayers().get(0);
			h.createBehavior(new TouchpadGUI(h));
			h.createBehavior(new ButtonsGUI(h));
		} else 
			createEntity(new VolumeWidget(), 0,0);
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

	@Override
	public void removeEntity(int id) {
		super.removeEntity(id);
		Entity e = getEntity(id);
		if(e instanceof HeatActor){
			for (Entity p : getPlayers()) {
				SushiHero h = (SushiHero) p;
				h.getHeatMap().removeActor(e);
			}
		}
	}

	@Override
	public Entity createEntity(Entity entity, float i, float j) {
		entity = super.createEntity(entity, i, j);
		if(entity instanceof HeatActor){
			for (Entity p : getPlayers()) {
				SushiHero h = (SushiHero) p;
				h.getHeatMap().addActor((HeatActor) entity);
			}
		}
		return entity;
	}
	
	public void restart() {
		createGameScreen(infos);
		score = false;
		/*
		float time = 0;
		if(isMobileDevice() && getInternetTest())
			time = Constants.screenTTL;

		clearGameScreen();
		createEntity(new AdScreen(time,new Runnable() {
			@Override
			public void run() {
				createGameScreen(infos);
				score = false;
			}
		}), new Vector2());
		 */
	}


	public static Vector2 snapToGrid(Vector2 pos) {
		pos.x = (float) Math.floor(pos.x/TILE_SIZE)*TILE_SIZE;
		pos.y = (float) Math.floor(pos.y/TILE_SIZE)*TILE_SIZE;
		return pos;
	}
}
