package game.genetics;

import engine.behavior.Behavior;


public class BehaviorGene {
	public Behavior behaviour;
	public float cost;
	
	public BehaviorGene(Behavior behaviour, float cost) {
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
		return behaviour.toString();
	}
	
}
