package game.genetics;

import engine.behavior.Behavior;


public class SkillGene {
	public Behavior behaviour;
	public float cost;
	
	public SkillGene(Behavior behaviour, float cost) {
		super();
		this.behaviour = behaviour;
		this.cost = cost;
	}
	
	public SkillGene(SkillGene skillGene) {
		this.cost = skillGene.cost;
		this.behaviour = skillGene.behaviour;
	}

	@Override
	public String toString() {
		return behaviour.toString();
	}
	
}
