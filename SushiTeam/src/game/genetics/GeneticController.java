package game.genetics;
import game.behavior.skill.Dodge;
import game.behavior.skill.Rally;
import game.behavior.tags.Leader;
import game.state.Charge;
import game.state.Follow;
import game.state.Seeking;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;


public class GeneticController {
	public Array<MoveGene> moves = new Array<MoveGene>();
	public Array<SkillGene> skills = new Array<SkillGene>();
	public Array<BehaviorGene> behaviors = new Array<BehaviorGene>();

	public Array<WaveGenome> genomes = new Array<WaveGenome>();
	public int max = 100;

	public GeneticController() {
		moves.add(new MoveGene(new Seeking(), 1));
		moves.add(new MoveGene(new Follow(),2));
		moves.add(new MoveGene(new Charge(), 4));

		skills.add(new SkillGene(Rally.class.getName(),10));
		skills.add(new SkillGene(Dodge.class.getName(),2));
		
		behaviors.add(new BehaviorGene(Leader.class.getName(),4));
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

	public MoveGene getRandomMove() {
		int move = MathUtils.random.nextInt(moves.size);

		return new MoveGene(moves.get(move));
	}
	
	public SkillGene getRandomSkill() {
		if(skills.size == 0)
			return null;
		int move = MathUtils.random.nextInt(skills.size);
		return new SkillGene(skills.get(move));
	}

	private BehaviorGene getRandomBehavior() {
		if(behaviors.size == 0)
			return null;
		int b = MathUtils.random.nextInt(behaviors.size);
		return new BehaviorGene(behaviors.get(b));
	}
	
	public SkillSet getRandomSkillSet() {
		MoveGene mv = getRandomMove();
		SkillGene skill = null;
		BehaviorGene b = null;
		if(MathUtils.randomBoolean()){
			skill = getRandomSkill();
		}
		if(MathUtils.randomBoolean()){
			b = getRandomBehavior();
		}
		SkillSet s = new SkillSet(mv,skill,b);
		return s;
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
			SkillSet set = getRandomSkillSet();
			g.pop.add(set);
			budget -= set.getCost();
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



	public static void main(String[] args) {
		GeneticController c =new GeneticController();
		int i = 0;
		for(i = 0;i < 10;i++){
			WaveGenome g = c.getWave(10, 2);
			System.out.println(g.toString());
		}
	}



}
