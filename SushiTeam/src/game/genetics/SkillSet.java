package game.genetics;

import engine.behavior.Behavior;
import game.behavior.skill.Skill;
import game.entity.mobs.Mob;

import com.badlogic.gdx.math.MathUtils;

public class SkillSet {
	public MoveGene mv;
	public SkillGene sk;
	public BehaviorGene b;
	public int mId = -1,sId = -1,bId = -1;

	public void init(GeneticController c, MoveGene m, SkillGene s,BehaviorGene b) {
		mv = m;
		sk = s;
		this.b = b;
	}
	
	public void init(GeneticController c, int mid, int sid,int bid) {
		mId = mid; 
		sId = sid;
		bId = bid;
		initSkills(c);
	}
	
	public void init(GeneticController c, SkillSet i) {
		mId = i.mId; 
		sId = i.sId;
		bId = i.bId;
		initSkills(c);
	}
	
	public void initRandom(GeneticController c) {
		// base move 
		mId = c.getRandomMove();

		// randomSkill
		if(MathUtils.randomBoolean()){
			sId = c.getRandomSkill();
		}

		// random behavior
		if(MathUtils.randomBoolean()){
			bId = c.getRandomBehavior();
		}
		initSkills(c);
	}
	
	private void initSkills(GeneticController c) {
		if(mId != -1)
			this.mv = new MoveGene(c.getMove(mId));
		if(sId != -1)
			this.sk = new SkillGene(c.getSkill(sId));
		if(bId != -1)
			this.b = new BehaviorGene(c.getBehavior(bId));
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
