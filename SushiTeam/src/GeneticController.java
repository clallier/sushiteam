import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;


public class GeneticController {
	public Array<WaveGene> moves = new Array<WaveGene>();
	public Array<WaveGene> skills = new Array<WaveGene>();
	public Array<WaveGenome> genones = new Array<WaveGenome>();
	public int max = 100;
	
	public GeneticController() {

	}

	public void addWave(WaveGenome g){
		int i = 0;
		for (WaveGenome w : genones) {
			if(w.compareTo(g) < 0){
				return;
			}
			i++;
		}
		if(i < max){
			genones.insert(i,g);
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
	
}
