package game.genetics;

import engine.behavior.Behavior;
import game.behavior.skill.Skill;
import game.entity.Mob;

public class SkillSet {
	public MoveGene mv;
	public SkillGene sk;
	public BehaviorGene b;
	
	public void initSkills(GeneticController c, SkillSetInfo i) {
		if(i.mId != -1)
			this.mv = new MoveGene(c.getMove(i.mId));
		if(i.sId != -1)
			this.sk = new SkillGene(c.getSkill(i.sId));
		if(i.bId != -1)
			this.b = new BehaviorGene(c.getBehavior(i.bId));
	}

	public float getCost() {
		float cost = mv.cost;
		if(sk != null)
			cost += sk.cost;
		if(b != null)
			cost += b.cost;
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
			return (Skill) mob.createBehavior(sk.behaviour);
		return null;
	}

	public Behavior createBehavior(Mob mob) {
		if(b != null)
			return mob.createBehavior(b.behaviour);
		return null;
	}

}
