package game.genetics;


public class SkillGene {
	public String behaviour;
	public float cost;
	
	public SkillGene(String behaviour, float cost) {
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
		return behaviour;
	}
	
}
