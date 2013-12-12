package game.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.utils.ObjectMap;

import engine.behavior.OrientedTextureRenderer;
import engine.entity.Entity;
import engine.fsm.FSM;
import engine.fsm.state.State;
import engine.render.OrientedAnim;
import game.SushiController;
import game.behavior.AnimSwapper;
import game.behavior.Dammageable;
import game.behavior.FSMBehaviour;
import game.behavior.collision.FOV;
import game.behavior.weapon.FlameThrower;
import game.constants.Models;
import game.state.Attacking;
import game.state.Rotate;
import game.transition.TargetFound;
import game.transition.TargetLost;

public class Turret extends Entity{
	
	public Turret(){
		setObstacle(true);
	}
	
	@Override
	protected void initFixture() {
		PolygonShape c = new PolygonShape();
		c.setAsBox(SushiController.TILE_SIZE/2f*0.9f, SushiController.TILE_SIZE/2*0.9f);
		getBody().createFixture(c,100f);
		setSize(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
		PolygonShape s = createFov(8, MathUtils.PI/8);
		getBody().createFixture(s,1).setSensor(true);
		
		
		getBody().setFixedRotation(true);
		getBody().setType(BodyType.KinematicBody);
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(0.5f,0.5f);
	}

	private PolygonShape createFov(float d,float a) {
		PolygonShape s = new PolygonShape();
		Vector2 o = new Vector2(0,0);
		Vector2 v1 = new Vector2(d*MathUtils.cos(a),d*MathUtils.sin(a));
		Vector2 v2 = new Vector2(v1.x,-v1.y);
		Vector2 array[] = {o,v2,v1};
		s.set(array);
		return s;
	}

	@Override
	protected void initActions() {
		super.initActions();
		mSimController.addObstacle(this);
		Dammageable d = (Dammageable) createBehavior(new Dammageable());
		d.setValues(5, 0);
		
		FOV fov = (FOV) createBehavior(new FOV());
		fov.setEnnemy(false);
		
		FlameThrower l = (FlameThrower) createBehavior(new FlameThrower());
		l.setUseAmmo(false);
		l.angle = MathUtils.PI/8;
		l.weaponH = 0;
		l.weaponW = 0;
		FSMBehaviour fsmb = (FSMBehaviour) createBehavior(new FSMBehaviour());
		FSM fsm = fsmb.getFsm();
		State s = fsm.createState(new Rotate(this,1.5f,1.5f));
		State s2 = fsm.createState(new Attacking(this, fov));
		
		fsm.createTransition(new TargetFound(fov), s.getId(), s2.getId());
		fsm.createTransition(new TargetLost(fov), s2.getId(), s.getId());
		
		OrientedTextureRenderer r = (OrientedTextureRenderer) setRenderer(new OrientedTextureRenderer());
		r.setTexture(Models.turret);
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		anims.put("default", Models.turret);
		AnimSwapper swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
	}

	
}
