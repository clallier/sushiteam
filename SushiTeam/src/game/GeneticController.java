package game;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;


public class GeneticController {
	public Array<WaveGene> moves = new Array<WaveGene>();
	public Array<WaveGene> skills = new Array<WaveGene>();
	public Array<WaveGenome> genomes = new Array<WaveGenome>();
	public int max = 100;
	
	public GeneticController() {
		moves.add(new WaveGene("Random", 1));
		moves.add(new WaveGene("Follow",2));
		moves.add(new WaveGene("Charge", 4));
		
		skills.add(new WaveGene("Rally",2));
	}

	public void addWave(WaveGenome g){
		int i = 0;
		for (WaveGenome w : genomes) {
			if(w.compareTo(g) < 0){
				return;
			}
			i++;
		}
		if(i < max){
			genomes.insert(i,g);
		}
	}

	public Array<WaveGene> getRandomGene() {
		Array<WaveGene> genes = new Array<WaveGene>();
		int move = MathUtils.random.nextInt(moves.size);
		genes.add(moves.get(move));
		if(MathUtils.randomBoolean()){
			int skill = MathUtils.random.nextInt(skills.size);
			genes.add(skills.get(skill));
		}
		return genes;
	}

	public WaveGenome getWave(float budget,int nbSpot) {
		if(genomes.size  > 0){
			return null;
		}else{
			return randGenome(budget,nbSpot);
		}
	}

	private WaveGenome randGenome(float budget,int nbSpot) {
		WaveGenome g = new WaveGenome(this, budget);
		while (budget >= 0){
			Array<WaveGene> indiv = getRandomGene();
			g.pop.add(indiv);
			budget -= getCost(indiv);
		}
		g.repartition = randRepartition(nbSpot,g.pop.size);
		return g;
	}

	private Array<Integer> randRepartition(int nbSpot, int size) {
		Array<Integer> pop = new Array<Integer>();
		int cnt = 0;
		for(int i = 0;i < nbSpot-1;i++){
			int nb = MathUtils.random.nextInt(size-cnt);
			pop.add(nb);
			cnt += nb;
		}
		pop.add(size-cnt);
		return pop;
	}

	private float getCost(Array<WaveGene> indiv) {
		float cost = 0;
		for (WaveGene g : indiv) {
			cost += g.cost;
		}
		return cost;
	}
	
	public static void main(String[] args) {
		GeneticController c =new GeneticController();
		int i = 0;
		for(i = 0;i < 10;i++){
			WaveGenome g = c.getWave(10, 2);
			System.out.println(g.toString());
		}
	}
	
}
