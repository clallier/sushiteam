package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import engine.fsm.FSM;
import game.behavior.FSMBehaviour;
import game.behavior.MoveRight;
import game.state.Attacking;
import game.state.Seeking;
import game.transition.TargetFound;
import game.transition.TargetLost;

public class Mob extends Entity {
	/*Line of sight fixture */
	private FOV fov;

	@Override
	protected void initActions() {
		super.initActions();
		try {
			setRenderer(Box2DRenderer.class.getName());
			createBehavior(MoveRight.class.getName());
			
			FSMBehaviour fsmb =createBehavior(FSMBehaviour.class.getName());
			
			fov = mSimController.createEntity(FOV.class.getName(), 0, 0);
			fov.setSubject(this);
			CircleShape circle = new CircleShape();
			circle.setRadius(64);
			fov.getBody().createFixture(circle, 1).setSensor(true);
			
			FSM fsm = fsmb.getFsm();
			Seeking s = fsm.createState(Seeking.class.getName());
			s.setEntity(this);
			Attacking a = fsm.createState(Attacking.class.getName());
			TargetFound f = fsm.createTransition(TargetFound.class.getName(), s.getId(), a.getId());
			f.setFov(fov);
			fsm.createTransition(TargetLost.class.getName(), a.getId(), s.getId());
			
			
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void initFixture() {
		CircleShape p = new CircleShape();
		p.setRadius(16);
		getBody().createFixture(p,1f);
		p = new CircleShape();
		p.setRadius(64);
		
	}

}
