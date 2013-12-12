package game.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

import engine.behavior.OrientedTextureRenderer;
import engine.entity.Entity;
import engine.entity.Notification;
import engine.fsm.FSM;
import engine.fsm.transition.AlwaysTrue;
import engine.fsm.transition.ComposedTransition;
import engine.fsm.transition.Transition;
import engine.render.OrientedAnim;
import game.SushiController;
import game.behavior.AnimSwapper;
import game.behavior.Dammageable;
import game.behavior.FSMBehaviour;
import game.behavior.HasteAura;
import game.behavior.HeatActor;
import game.behavior.MoveController;
import game.behavior.OrientController;
import game.behavior.SlowFog;
import game.behavior.collision.Bash;
import game.behavior.collision.EnnemyTAG;
import game.behavior.collision.FOV;
import game.behavior.collision.MobCollider;
import game.behavior.collision.PheromonFOV;
import game.behavior.collision.WaypointListener;
import game.behavior.skill.Skill;
import game.behavior.tags.Leader;
import game.behavior.weapon.MobSuicide;
import game.behavior.weapon.Spit;
import game.constants.Constants;
import game.constants.Models;
import game.genetics.MoveGene;
import game.gui.MobGUI;
import game.message.GameScoreMsg;
import game.state.ExecSkill;
import game.state.MoveState;
import game.state.StickTarget;
import game.transition.CooldownReady;
import game.transition.HeroTargeted;
import game.transition.TargetFound;
import game.transition.TargetLost;

public class Mob extends Entity implements HeatActor{
	protected MoveController move;
	protected WaveController wave;
	public MoveState ms;
	protected FSM fsm;
	public FOV fov;
	protected float score = 17;
	private Dammageable dammage;
	protected OrientedTextureRenderer r;
	private MobCollider collider;
	private WaypointListener listener;
	private PolygonShape box;
	AnimSwapper swapper;
	private Fixture circle;
	private Fixture body;
	
	public void setValues( WaveController waveController, float speed,float dirX,float dirY ) {
		wave = waveController;
		if(dirX < -1) dirX = -1;
		if(dirX > 1 ) dirX = 1;
		if(dirY < -1) dirY = -1;
		if(dirY > 1 ) dirY = 1;
		if(ms != null)
			ms.setOrientation(dirX, dirY);
		if(move != null)
			move.setSpeed(speed);
	}

	/**/
	@Override
	protected void initActions() {
		super.initActions();

		
		r = (OrientedTextureRenderer) setRenderer(new OrientedTextureRenderer());
		r.setTexture(new OrientedAnim(Models.mob));
		// TAG
		createBehavior(new EnnemyTAG());
		// CollisionListener
		listener = (WaypointListener) createBehavior(new WaypointListener());
		collider = (MobCollider) createBehavior(new MobCollider());
		// Damages
		dammage = (Dammageable) createBehavior(new Dammageable());
		dammage.setValues(1f, 0f);
		//Move random
		move = (MoveController) createBehavior(new MoveController());
		//Bash
		createBehavior(new Bash());
		// FOV
		fov = (FOV) createBehavior(new PheromonFOV());
		fov.setEnnemy(true);
		// FSMBehvior
		createBehavior(new OrientController(true));
		FSMBehaviour fsmb =(FSMBehaviour) createBehavior(new FSMBehaviour());		
		fsm = fsmb.getFsm();
		createBehavior(new MobGUI());
	}

	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(MathUtils.random.nextFloat() < Constants.textProba/1000){
			int i = MathUtils.random.nextInt(Constants.texts.size);
			mSimController.createEntity(new Notification(Constants.texts.get(i)), (int)getBody().getPosition().x, (int)getBody().getPosition().y);
		}
	}

	public void initFsm(MoveGene mv, Skill s, int waveId) {

		// seeking
		mv.behaviour.setEntity(this);
		MoveState move = (MoveState) fsm.createState(mv.behaviour);
		ms = move;
		ms.setFov(fov);
		ms.setColliders(listener, collider);

		ExecSkill skill = (ExecSkill) fsm.createState(new ExecSkill(this, s));
		// following (run & dodge)
		StickTarget f = (StickTarget) fsm.createState(new StickTarget(this,-1,fov));
		f.setEntity(this);
		f.setFov(fov);
		TargetFound sf = (TargetFound) fsm.createTransition(new TargetFound(), move.getId(), f.getId());
		fsm.createTransition(new AlwaysTrue(), skill.getId(),f.getId());
		sf.setFov(fov);

		TargetLost fs = (TargetLost) fsm.createTransition(new TargetLost(), f.getId(), move.getId());
		fs.setFov(fov);	
		CooldownReady cd = new CooldownReady(skill.getSkill());
		HeroTargeted t = new HeroTargeted(f);
		Array<Transition> ts = new Array<Transition>();
		ts.add(cd);
		ts.add(t);
		fsm.createTransition(new ComposedTransition(ts), f.getId(), skill.getId());
		initTexture();

	}

	private void initTexture() {
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();

		if(hasBehaviour(Spit.class)){
			dammage.setValues(Constants.spitterHP,	0);
			box.setAsBox(Constants.mushSize.x, Constants.mushSize.y);
			setSize(Constants.mushSize.x, Constants.mushSize.y);
			anims.put("default", Models.mushStop);
			anims.put("running", Models.mush);
			anims.put("bash", Models.mushBash);
		}else{
			if(hasBehaviour(MobSuicide.class)){
				removeBehavior(Bash.class);
				anims.put("default", Models.SplatcherStop);
				anims.put("running", Models.Splatcher);
				dammage.setValues(Constants.bombersHP,	0);
				box.setAsBox(Constants.splatcherSize.x, Constants.splatcherSize.y);
				setSize(Constants.splatcherSize.x, Constants.splatcherSize.y);
			}else{
				if(hasBehaviour(SlowFog.class)){
					dammage.setValues(Constants.masherHP,	0);
					anims.put("default", Models.masherStop);
					anims.put("running", Models.masher);
					anims.put("bash", Models.masherBash);
					box.setAsBox(Constants.masherSize.x, Constants.masherSize.y);
					setSize(Constants.masherSize.x, Constants.masherSize.y);
				}else{
					if(hasBehaviour(Leader.class)){
						dammage.setValues(Constants.leaderHP,	0);
						anims.put("default", Models.leaderStop);
						anims.put("running", Models.leader);
						anims.put("bash", Models.leaderBash);
						box.setAsBox(Constants.mobSize.x, Constants.mobSize.y);
						body.setDensity(10);
						setSize(Constants.mobSize.x, Constants.mobSize.y);
					}else{
						anims.put("default", Models.mobStop);
						anims.put("running", Models.mob);
						anims.put("bash", Models.mobBash);
						box.setAsBox(Constants.mobSize.x, Constants.mobSize.y);
						setSize(Constants.mobSize.x, Constants.mobSize.y);
					}
				}
			}
		}
		
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
		setKarma();
	}

	private void setKarma() {
		// haste 
		if(hasBehaviour(HasteAura.class)) {
			swapper.setMod("karma", Models.karmaBlue);
			setFovRadius(6f);

		} 
		
		// Sayan !
		else if(hasBehaviour(SlowFog.class)) {
			swapper.setMod("karma", Models.karmaRed);
			setFovRadius(6f);

		}
	}

	public MoveState getMs() {
		return ms;
	}

	public void setMs(MoveState ms) {
		this.ms = ms;
	}

	@Override
	protected void initFixture() {

		
		getBody().setFixedRotation(true);
		PolygonShape p = new PolygonShape();
		p.setAsBox(Constants.mushSize.x,Constants.mushSize.y);
		Fixture f = getBody().createFixture(p,1f);
		f.setSensor(true);
		box = (PolygonShape) f.getShape();
		
		CircleShape c = new CircleShape();
		c.setRadius(SushiController.TILE_SIZE/2);
		c.setPosition(new Vector2(0,-Constants.mushSize.y));
		body = getBody().createFixture(c,1f);
		getBody().setFixedRotation(true);
	}

	/**
	 * @return the dammage
	 */
	public Dammageable getDammage() {
		return dammage;
	}

	@Override
	protected Vector2 initSize() {
		return Constants.mobSize;
	}


	@Override
	public void dispose() {
		super.dispose();
		if(getDammage().getPV() == 0){
			if(wave != null){
				int s = (int)(score * wave.updateChainModifier(1));
				mSimController.createEntity(new Notification("+"+s), (int)getBody().getPosition().x, (int)getBody().getPosition().y);
				mSimController.sendMessage(new GameScoreMsg(s));
			}
		}
	}

	public void setFovRadius(float radius) {
		if(circle == null){
			CircleShape circles = new CircleShape();
			circle = getBody().createFixture(circles, 0);	
			circle.setSensor(true);
		}
		circle.getShape().setRadius(0);
	}

	@Override
	public int getHeatValue() {
		return 1;
	}

	@Override
	public Vector2 getBodyCenter(){
		Vector2 p = getBody().getPosition();
		p.y -= Constants.mushSize.y;
		return p;
	}
	
	@Override
	public Vector2 getCenterOfHeat() {
		return getBody().getPosition();
	}

	@Override
	public int getRange() {
		return 0;
	}
}
