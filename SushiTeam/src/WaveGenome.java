import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;


public class WaveGenome implements Comparable<WaveGenome>{
	public GeneticController g;
	public int bugdet;
	public Array<Array<WaveGene>> pop = new Array<Array<WaveGene>>();
	public Array<Integer> repartition = new Array<Integer>();
	public int score;
	
	public WaveGenome(GeneticController g, int bugdet) {
		super();
		this.g = g;
		bugdet = bugdet;
		this.pop = new Array<Array<WaveGene>>();
		this.repartition = new Array<Integer>();
	}
	
	public WaveGenome(GeneticController g, int bugdet,
			Array<Array<WaveGene>> pop, Array<Integer> repartition) {
		super();
		this.g = g;
		bugdet = bugdet;
		this.pop = pop;
		this.repartition = repartition;
	}



	public WaveGenome mutate(float factor){
		for(int i = 0 ; i < pop.size*factor;i++){
			int k = MathUtils.random.nextInt(pop.size);
			Array<WaveGene> genes = pop.removeIndex(k);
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



	public int getBugdet() {
		return bugdet;
	}


	public void setBugdet(int bugdet) {
		this.bugdet = bugdet;
	}

	@Override
	public int compareTo(WaveGenome o) {
		return score - o.score;
	}


}
