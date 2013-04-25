package game.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import engine.fsm.FSM;
import game.behavior.Dammageable;
import game.behavior.FSMBehaviour;
import game.behavior.MoveRandom;
import game.behavior.collision.FOV;
import game.behavior.collision.PheromonFOV;
import game.state.Following;
import game.state.Seeking;
import game.transition.TargetFound;
import game.transition.TargetLost;

public class Mob extends Entity {
	
	Array<Integer> mPath;
	float mDirX, mDirY, mSpeed; // mDirX, mDirY are the weights used for probas
	boolean mCanDodge;
	
	public void setValues(float dirX, float dirY, float speed, boolean canDodge ) {
		mDirX = dirX;
		mDirY = dirY;
		mSpeed = speed;
		mCanDodge = canDodge;
	}
	
	/**/
	@Override
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		super.initActions();
		setRenderer(Box2DRenderer.class.getName());
		
		// Damages
		Dammageable d = createBehavior(Dammageable.class.getName());
		d.setValues(10f, 0f);
		
		//Move random
		createBehavior(MoveRandom.class.getName());	
		
		// FOV
		FOV fov = createBehavior(PheromonFOV.class.getName());
		
		// FSMBehvior
		FSMBehaviour fsmb =createBehavior(FSMBehaviour.class.getName());		
		FSM fsm = fsmb.getFsm();
		
		// seeking (play path)
		genPath();
		Seeking s = fsm.createState(Seeking.class.getName());
		s.setEntity(this);
		s.setPath(mPath);
		
		// following (run & dodge)
		Following f = fsm.createState(Following.class.getName());
		f.setEntity(this);
		f.setFov(fov);
		f.setCanDodge(mCanDodge);
		
		// attacking
		Attacking a = fsm.createState(Attacking.class.getName());
		a.setEntity(this);
		a.setDist(fov);
		
		TargetFound tf = fsm.createTransition(TargetFound.class.getName(), s.getId(), f.getId());
		f.setFov(fov);
		TargetLost tl = fsm.createTransition(TargetLost.class.getName(), f.getId(), s.getId());
		tl.setFov(fov);
		
		
		
	}

	@Override
	protected void initFixture() {
		CircleShape p = new CircleShape();
		p.setRadius(1f);
		getBody().createFixture(p,1f);
		CircleShape circle = new CircleShape();
		circle.setRadius(10f);
		getBody().createFixture(circle, 0).setSensor(true);
	}
	
	protected void genPath() {
		mPath.clear();
		
		for(int i=0; i<50; ++i)
			mPath.add(MathUtils.random(3));
	}

}
