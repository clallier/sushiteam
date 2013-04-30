package game;

public class WaveGene {
	public String behaviour;
	public float cost;
	
	public WaveGene(String behaviour, float cost) {
		super();
		this.behaviour = behaviour;
		this.cost = cost;
	}
	
	@Override
	public String toString() {
		return behaviour;
	}
	
}
