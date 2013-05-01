package game.genetics;

import engine.behavior.Behavior;
import game.behavior.skill.Skill;
import game.entity.Mob;


public class SkillSet {
	public MoveGene mv;
	public SkillGene sk;
	public BehaviorGene b;
	
	public SkillSet(MoveGene mv, SkillGene sk,BehaviorGene b) {
		super();
		this.mv = mv;
		this.sk = sk;
		this.b = b;
		
	}
	public float getCost() {
		float cost = mv.cost;
		if(sk != null)
			cost += sk.cost;
		return cost;
	}
	
	@Override
	public String toString() {
		String s = mv.toString();
		if(sk != null)
			s += sk.toString();
		return s;
	
	}
	
	public Skill createSkill(Mob mob) {
		if(sk != null)
			try {
				return mob.createBehavior(sk.behaviour);
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
		return null;
	}
	
	public Behavior createBehavior(Mob mob) {
		if(b != null)
			try {
				return mob.createBehavior(b.behaviour);
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
		return null;
	}
	
}
