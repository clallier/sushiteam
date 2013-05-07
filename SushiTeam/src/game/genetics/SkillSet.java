package game.genetics;

import engine.behavior.Behavior;
import game.behavior.skill.Skill;
import game.entity.Mob;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


public class SkillSet implements Externalizable{
	public MoveGene mv;
	public SkillGene sk;
	public BehaviorGene b;
	public int mId,sId,bId;
	private GeneticController controller;

	public SkillSet(GeneticController c,int mid, int sid,int bid) {
		super();
		controller = c;
		mId = mid; sId = sid;
		initSkills();


	}
	private void initSkills() {
		if(mId != -1)
			this.mv = new MoveGene(controller.getMove(mId));
		if(sId != -1)
			this.sk = new SkillGene(controller.getSkill(sId));
		if(bId != -1)
			this.b = new BehaviorGene(controller.getBehavior(bId));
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
	@Override
	public void readExternal(ObjectInput in) throws IOException,
	ClassNotFoundException {
		mId = in.readInt();
		sId = in.readInt();
		mId = in.readInt();
		initSkills();
	}

	@Override
	public void writeExternal(ObjectOutput out) throws IOException {
		out.writeInt(mId);
		out.writeInt(sId);
		out.writeInt(mId);
	}

}
