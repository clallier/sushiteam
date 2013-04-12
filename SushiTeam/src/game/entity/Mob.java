package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import engine.fsm.FSM;
import game.behavior.FOV;
import game.behavior.FSMBehaviour;
import game.behavior.Move;
import game.state.Attacking;
import game.state.Seeking;
import game.transition.TargetFound;
import game.transition.TargetLost;

public class Mob extends Entity {
	/*Line of sight fixture */
	@Override
	protected void initActions() {
		super.initActions();
		try {
			setRenderer(Box2DRenderer.class.getName());
			createBehavior(Move.class.getName());
			
			FSMBehaviour fsmb =createBehavior(FSMBehaviour.class.getName());
			
			FOV fov = createBehavior(FOV.class.getName());
			fov.setSubject(this);
			
			FSM fsm = fsmb.getFsm();
			Seeking s = fsm.createState(Seeking.class.getName());
			s.setEntity(this);
			Attacking a = fsm.createState(Attacking.class.getName());
			a.setEntity(this);
			TargetFound f = fsm.createTransition(TargetFound.class.getName(), s.getId(), a.getId());
			f.setFov(fov);
			TargetLost l = fsm.createTransition(TargetLost.class.getName(), a.getId(), s.getId());
			l.setFov(fov);
			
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
		p.setRadius(1f);
		getBody().createFixture(p,1f);
		CircleShape circle = new CircleShape();
		circle.setRadius(10f);
		getBody().createFixture(circle, 0).setSensor(true);


		
	}

}
