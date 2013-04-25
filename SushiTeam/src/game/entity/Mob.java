package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;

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
	/*Line of sight fixture */
	@Override
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		super.initActions();
		setRenderer(Box2DRenderer.class.getName());
		Dammageable d = createBehavior(Dammageable.class.getName());
		d.setValues(2f, 0f);
		createBehavior(MoveRandom.class.getName());
			
		FSMBehaviour fsmb =createBehavior(FSMBehaviour.class.getName());		
		FOV fov = createBehavior(PheromonFOV.class.getName());
			
		FSM fsm = fsmb.getFsm();
		Seeking s = fsm.createState(Seeking.class.getName());
		s.setEntity(this);
		Following a = fsm.createState(Following.class.getName());
		a.setEntity(this);
		a.setFov(fov);
		TargetFound f = fsm.createTransition(TargetFound.class.getName(), s.getId(), a.getId());
		f.setFov(fov);
		TargetLost l = fsm.createTransition(TargetLost.class.getName(), a.getId(), s.getId());
		l.setFov(fov);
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

}
