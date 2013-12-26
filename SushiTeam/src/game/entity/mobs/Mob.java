package game.entity.mobs;

import box2dLight.ConeLight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.Array;

import engine.SimulationRenderer;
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
import game.behavior.HeatActor;
import game.behavior.InertiaMoveController;
import game.behavior.MoveController;
import game.behavior.OrientController;
import game.behavior.collision.Bash;
import game.behavior.collision.FOV;
import game.behavior.collision.PheromonFOV;
import game.behavior.skill.Skill;
import game.constants.Constants;
import game.constants.Constants.CollideType;
import game.constants.Models;
import game.entity.WaveController;
import game.gui.MobGUI;
import game.message.GameScoreMsg;
import game.state.ExecSkill;
import game.state.HeatmapMotion;
import game.state.MoveState;
import game.state.StickTarget;
import game.transition.CooldownReady;
import game.transition.HeroTargeted;
import game.transition.TargetFound;
import game.transition.TargetLost;

public abstract class Mob extends Entity implements HeatActor{
	protected MoveController move;
	protected WaveController wave;
	public MoveState ms;
	protected FSM fsm;
	public FOV fov;
	protected float score = 17;
	protected Dammageable dammage;
	protected OrientedTextureRenderer r;
	//private MobCollider collider;
	protected PolygonShape box;
	AnimSwapper swapper;
	private Fixture circle;
	//protected Fixture body;
	protected ConeLight l;
	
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
		l = new ConeLight(SimulationRenderer.rayHandler, 256, new Color(0x92FF82ff), 4f*SushiController.TILE_SIZE, 0, 0, 0,10f );
		// TAG
		//createBehavior(new EnnemyTAG());
		//collider = (MobCollider) createBehavior(new MobCollider());
		// Damages
		dammage = (Dammageable) createBehavior(new Dammageable());
		dammage.setValues(1f, 0f);
		//Move random
		move = (InertiaMoveController) createBehavior(new InertiaMoveController());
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
		l.setPosition(getAbsolutePosition());
		l.setDirection(getAngle());
		if(MathUtils.random.nextFloat() < Constants.textProba/1000){
			int i = MathUtils.random.nextInt(Constants.texts.size);
			mSimController.registerEntity(new Notification(Constants.texts.get(i)),getRelativePosition());
		}
	}

	public void initFsm(Skill s) {

		// seeking
		MoveState move = (MoveState) fsm.createState(new HeatmapMotion(this));
		ms = move;
		ms.setFov(fov);
		//ms.setColliders(collider);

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

	protected abstract void initTexture();

	public MoveState getMs() {
		return ms;
	}

	public void setMs(MoveState ms) {
		this.ms = ms;
	}

	@Override
	protected void initFixture() {


		getBody().setFixedRotation(true);
		
		// 2 fixtures : 
		//   - first is used by bullets collision
		FixtureDef fixBullet = new FixtureDef();
		box = new PolygonShape();
		box.setAsBox(Constants.mobSize.x, Constants.mobSize.y);
		fixBullet.shape = box;
		fixBullet.filter.categoryBits = CollideType.enemyHit.v();
		fixBullet.filter.maskBits 	= (short)CollideType.bullet.v();
		fixBullet.density = 10;
		getBody().createFixture(fixBullet);
		
		//   - second is used by pathfinding
		FixtureDef fixPath = new FixtureDef();
		CircleShape c = new CircleShape();
		c.setRadius(SushiController.TILE_SIZE/2);
		c.setPosition(new Vector2(0,-Constants.mobSize.y));
		fixPath.shape = c;
		fixPath.filter.categoryBits = CollideType.enemyPath.v();
		fixPath.filter.maskBits 	= (short)(CollideType.block.v() | CollideType.ally.v() | CollideType.enemyPath.v() | CollideType.light.v() | CollideType.collectable.v() );
		fixPath.restitution 		= 0.5f;
		getBody().createFixture(fixPath);
		getBody().setFixedRotation(true);
	}

	/**d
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
				mSimController.registerEntity(new Notification("+"+s),getRelativePosition());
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
		return 0;
	}

	@Override
	public Vector2 getBodyCenter(){
		Vector2 p = getBody().getPosition();
		p.y -= Constants.mushSize.y;
		return p;
	}

	@Override
	public Vector2 getCenterOfHeat() {
		Vector2 pos = getRelativePosition();
		pos.y -= Constants.mushSize.y;
		return pos;
	}

	@Override
	public float getRange() {
		return 0;
	}
	@Override
	public float getHeatOrientation() {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public float getHeatAngle() {
		// TODO Auto-generated method stub
		return 0;
	}
}
