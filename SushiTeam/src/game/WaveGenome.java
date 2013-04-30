package game;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;


public class WaveGenome implements Comparable<WaveGenome>{
	public GeneticController g;
	public float bugdet;
	public Array<Array<WaveGene>> pop = new Array<Array<WaveGene>>();
	public Array<Integer> repartition = new Array<Integer>();
	public float score;

	public WaveGenome(GeneticController g, float bugdet) {
		super();
		this.g = g;
		this.bugdet = bugdet;
		this.pop = new Array<Array<WaveGene>>();
		this.repartition = new Array<Integer>();
	}

	public WaveGenome(GeneticController g, float bugdet,
			Array<Array<WaveGene>> pop, Array<Integer> repartition) {
		super();
		this.g = g;
		this.bugdet = bugdet;
		this.pop = pop;
		this.repartition = repartition;
	}



	public WaveGenome mutate(float factor){
		for(int i = 0 ; i < pop.size*factor;i++){
			int k = MathUtils.random.nextInt(pop.size);
			pop.removeIndex(k);
		}
		float cost = computeCost();
		while(cost < bugdet){
			Array<WaveGene> genes = g.getRandomGene();
			for (WaveGene waveGene : genes) {
				cost += waveGene.cost;
			}
			pop.add(genes);
		}
		return this;
	}

	private float computeCost() {
		float cost = 0;
		for (Array<WaveGene> genes : pop) {
			for (WaveGene waveGene : genes) {
				cost+=waveGene.cost;
			}
		}
		return cost;
	}


	public WaveGenome cross(WaveGenome gen){
		float cost = 0;
		WaveGenome cross = new WaveGenome(g,bugdet);
		while(cost < bugdet){
			if(MathUtils.random.nextBoolean()){
				//First genome
				int i = MathUtils.random.nextInt(pop.size);
				cross.pop.add(pop.get(i));
			}else{
				//Second genome
				int i = MathUtils.random.nextInt(gen.pop.size);
				cross.pop.add(gen.pop.get(i));
			}
		}
		cross.repartition = repartition; //TODO Cross repartition

		return this;
	}



	public float getBugdet() {
		return bugdet;
	}


	public void setBugdet(int bugdet) {
		this.bugdet = bugdet;
	}

	@Override
	public int compareTo(WaveGenome o) {
		if(score < o.score)
			return -1;
		else
			return 1;
	}
	
	@Override
	public String toString() {
		String s = "";
		for (Integer i : repartition) {
			s += i + " " ;
		}
		s += "\n";
		
		int i = 0;
		for (Array<WaveGene> genes : pop) {
			s += i + " : ";
			for (WaveGene g : genes) {
				s += g.toString();
				s += " " ;
			}
			s += "\n";
			i++;
		}
		return s;
	}


}
