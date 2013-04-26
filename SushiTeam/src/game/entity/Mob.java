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
import game.state.Following;
import game.state.Seeking;
import game.transition.TargetFound;
import game.transition.TargetLost;

public class Mob extends Entity {
	protected MoveRandom move;
	protected Seeking s ;
	
	public void setValues(float dirX, float dirY, float speed ) {
		
		if(dirX < -1) dirX = -1;
		if(dirX > 1 ) dirX = 1;
		if(dirY < -1) dirY = -1;
		if(dirY > 1 ) dirY = 1;
		
		if(move != null)
			move.setSpeed(speed);
		
		if(s != null)
			s.setOrientation(dirX , dirY);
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

		// FOV
		FOV fov = createBehavior(PheromonFOV.class.getName());
		fov.setEnnemy(true);
		// FSMBehvior
		FSMBehaviour fsmb =createBehavior(FSMBehaviour.class.getName());		
		FSM fsm = fsmb.getFsm();
		
		// seeking
		Seeking s = fsm.createState(Seeking.class.getName());
		s.setEntity(this);
		
		// following (run & dodge)
		Following f = fsm.createState(Following.class.getName());
		f.setEntity(this);
		f.setFov(fov);
		
		createBehavior(Bash.class.getName());
		TargetFound sf = fsm.createTransition(TargetFound.class.getName(), s.getId(), f.getId());
		sf.setFov(fov);
		TargetLost fs = fsm.createTransition(TargetLost.class.getName(), f.getId(), s.getId());
		fs.setFov(fov);	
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
