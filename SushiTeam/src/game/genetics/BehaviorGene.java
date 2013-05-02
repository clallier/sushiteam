package game.genetics;


public class BehaviorGene {
	public String behaviour;
	public float cost;
	
	public BehaviorGene(String behaviour, float cost) {
		super();
		this.behaviour = behaviour;
		this.cost = cost;
	}
	
	public BehaviorGene(BehaviorGene be) {
		this.cost = be.cost;
		this.behaviour = be.behaviour;
	}

	@Override
	public String toString() {
		return behaviour;
	}
	
}
