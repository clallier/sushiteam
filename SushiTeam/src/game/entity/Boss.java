package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import engine.fsm.FSM;
import engine.fsm.State;
import game.behavior.FSMBehaviour;
import game.behavior.MoveRandom;
import game.behavior.skill.RotatingLaser;
import game.behavior.weapon.Laser;
import game.state.ExecSkill;
import game.state.Seeking;
import game.transition.CooldownReady;
import game.transition.OnCooldown;

public class Boss extends Entity{

	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(3);
		getBody().createFixture(c,1);
		getBody().setFixedRotation(true);

	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		setRenderer(Box2DRenderer.class.getName());
		Laser l = createBehavior(Laser.class.getName());
		RotatingLaser rot = createBehavior(RotatingLaser.class.getName());
		createBehavior(MoveRandom.class.getName());
		rot.setCooldown(2000);
		rot.setExecTime(1000);
		rot.setLaser(l);
		
		FSMBehaviour fsmb = createBehavior(FSMBehaviour.class.getName());
		FSM fsm = fsmb.getFsm();
		State seek = fsm.createState(new Seeking(this));
		State skill = fsm.createState(new ExecSkill(this,rot));
		fsm.createTransition(new CooldownReady(rot), seek.getId(), skill.getId());
		fsm.createTransition(new OnCooldown(rot), skill.getId(), seek.getId());
	}

}
