package game.genetics;

import game.state.MoveState;

public class MoveGene {
	public MoveState behaviour;
	public float cost;
	
	public MoveGene(MoveState behaviour, float cost) {
		super();
		this.behaviour = behaviour;
		this.cost = cost;
	}
	
	public MoveGene(MoveGene moveGene) {
		this.cost = moveGene.cost;
		this.behaviour = moveGene.behaviour.getClone();
	}

	@Override
	public String toString() {
		return behaviour.getClass().getName();
	}
	
}
