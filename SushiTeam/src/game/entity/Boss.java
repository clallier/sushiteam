package game.entity;

import engine.fsm.State;
import game.behavior.Move;
import game.behavior.skill.RotatingLaser;
import game.behavior.skill.Skill;
import game.behavior.weapon.Laser;
import game.genetics.MoveGene;
import game.state.ExecSkill;
import game.state.Wait;
import game.transition.CooldownReady;
import game.transition.OnCooldown;
import game.transition.TimeTransition;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;

public class Boss extends Mob{

	@Override
	protected void initFixture() {
		PolygonShape c = new PolygonShape();
		c.setAsBox(3, 3);
		getBody().createFixture(c,1);
		getBody().setFixedRotation(true);
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {

		super.initActions();
		getDammage().setValues(40, 0);
	}
	public void initFsm(MoveGene mv, Skill s) throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		super.initFsm(mv, s);

		Laser l = createBehavior(Laser.class.getName());
		
		RotatingLaser rot = createBehavior(RotatingLaser.class.getName());
		rot.setCooldown(5000);
		rot.setExecTime(1000);
		rot.setLaser(l);
		move = createBehavior(Move.class.getName());

		State skill = fsm.createState(new ExecSkill(this,rot));
		State wait = fsm.createState(new Wait());
		fsm.createTransition(new TimeTransition(1000), wait.getId(), skill.getId());
		fsm.createTransition(new CooldownReady(rot), ms.getId(), wait.getId());
		fsm.createTransition(new OnCooldown(rot), skill.getId(), ms.getId());
		
	}
	
	@Override
	protected Vector2 initSize() {
		return new Vector2(3,3);
	}
	
}
