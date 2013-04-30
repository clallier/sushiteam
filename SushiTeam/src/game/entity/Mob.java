package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import engine.fsm.FSM;
import game.behavior.Dammageable;
import game.behavior.FSMBehaviour;
import game.behavior.MoveRandom;
import game.behavior.collision.Bash;
import game.behavior.collision.EnnemyTAG;
import game.behavior.collision.FOV;
import game.behavior.collision.PheromonFOV;
import game.state.ExecSkill;
import game.state.StickTarget;
import game.state.MoveState;
import game.transition.AlwaysTrue;
import game.transition.CooldownReady;
import game.transition.TargetFound;
import game.transition.TargetLost;

public class Mob extends Entity {
	protected MoveRandom move;
	private FSM fsm;
	private FOV fov;
	
	public void setValues( float speed ) {
		
		/*if(dirX < -1) dirX = -1;
		if(dirX > 1 ) dirX = 1;
		if(dirY < -1) dirY = -1;
		if(dirY > 1 ) dirY = 1;*/
		
		if(move != null)
			move.setSpeed(speed);
		
		
	}
	
	/**/
	@Override
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		super.initActions();
		setRenderer(Box2DRenderer.class.getName());
		createBehavior(EnnemyTAG.class.getName());
		// Damages
		Dammageable d = createBehavior(Dammageable.class.getName());
		d.setValues(2f, 0f);
		//Move random
		move = createBehavior(MoveRandom.class.getName());
		createBehavior(Bash.class.getName());
		// FOV
		fov = createBehavior(PheromonFOV.class.getName());
		fov.setEnnemy(true);
		// FSMBehvior
		FSMBehaviour fsmb =createBehavior(FSMBehaviour.class.getName());		
		fsm = fsmb.getFsm();
	}
	
	
	public void initFsm(MoveState mv, ExecSkill skill){
		// seeking
		fsm.createState(mv);
		fsm.createState(skill);
		// following (run & dodge)
		StickTarget f = fsm.createState(StickTarget.class.getName());
		f.setEntity(this);
		f.setFov(fov);
		TargetFound sf = fsm.createTransition(TargetFound.class.getName(), mv.getId(), skill.getId());

		fsm.createTransition(new AlwaysTrue(), skill.getId(),f.getId());
		sf.setFov(fov);
		
		TargetLost fs = fsm.createTransition(TargetLost.class.getName(), skill.getId(), mv.getId());
		fs.setFov(fov);	
		
		fsm.createTransition(new CooldownReady(skill.getSkill()), f.getId(), skill.getId());
		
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
