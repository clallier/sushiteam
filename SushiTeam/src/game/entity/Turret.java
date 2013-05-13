package game.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.TextureRenderer;
import engine.fsm.FSM;
import engine.fsm.State;
import game.Constants;
import game.Textures;
import game.behavior.Dammageable;
import game.behavior.FSMBehaviour;
import game.behavior.collision.FOV;
import game.behavior.tags.HeroTAG;
import game.behavior.weapon.FlameThrower;
import game.state.Attacking;
import game.state.Rotate;
import game.transition.TargetFound;
import game.transition.TargetLost;

public class Turret extends Entity{
	
	@Override
	protected void initFixture() {
		PolygonShape c = new PolygonShape();
		c.setAsBox(1.5f, 1.5f);
		getBody().createFixture(c,1);
		PolygonShape s = createFov(16, MathUtils.PI/6);
		getBody().createFixture(s,1).setSensor(true);
		
		PolygonShape s1 = new PolygonShape();
		s1.setAsBox(1f, .1f);
		getBody().createFixture(s1,0);
		getBody().setType(BodyType.KinematicBody);
	}
	
	@Override
	protected void initBody(Vector2 pos) {
		super.initBody(pos);
		setmScale(Constants.baseScale);
	};
	
	@Override
	protected Vector2 initSize() {
		return new Vector2(1.5f,1.5f);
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
	protected void initActions() throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {
		super.initActions();
		TextureRenderer render = setRenderer(TextureRenderer.class.getName());
		render.setTexture(Textures.turret);
		
		createBehavior(HeroTAG.class.getName());
		Dammageable d = createBehavior(Dammageable.class.getName());
		d.setValues(10, 0);
		
		FOV fov = createBehavior(FOV.class.getName());
		fov.setEnnemy(false);
		
		FlameThrower l = createBehavior(FlameThrower.class.getName());
		l.setUseAmmo(false);
		
		FSMBehaviour fsmb = createBehavior(FSMBehaviour.class.getName());
		FSM fsm = fsmb.getFsm();
		State s = fsm.createState(new Rotate(this,1.5f,1.5f));
		State s2 = fsm.createState(new Attacking(this, fov));
		
		fsm.createTransition(new TargetFound(fov), s.getId(), s2.getId());
		fsm.createTransition(new TargetLost(fov), s2.getId(), s.getId());

	}

}
