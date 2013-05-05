package game.genetics;
import game.SushiGame;
import game.behavior.skill.Dodge;
import game.behavior.skill.Rally;
import game.behavior.tags.Leader;
import game.state.Charge;
import game.state.Follow;
import game.state.RandomMotion;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Comparator;
import java.util.HashMap;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;


public class GeneticController {
	public Array<MoveGene> moves = new Array<MoveGene>();
	public Array<SkillGene> skills = new Array<SkillGene>();
	public Array<BehaviorGene> behaviors = new Array<BehaviorGene>();
	public HashMap<Integer,Array<WaveGenome>> genomes = new HashMap<Integer,Array<WaveGenome>>();
	public Array<WaveGenome> currentPop = new Array<WaveGenome>();
	
	public int budgetSlice = 10;
	public Comparator<WaveGenome> compar;
	int popSize = 250;
	public int max = 1000;
	private float randomProp = 0.5f;
	float pressure = 0.2f;
	float mutation = 0.1f;
	public static final String GenomeLibrary = "genomes";

	public GeneticController() {
		moves.add(new MoveGene(new RandomMotion(), 1));
		moves.add(new MoveGene(new Follow(),2));
		moves.add(new MoveGene(new Charge(), 4));

		skills.add(new SkillGene(Rally.class.getName(),10));
		skills.add(new SkillGene(Dodge.class.getName(),2));

		behaviors.add(new BehaviorGene(Leader.class.getName(),4));
		compar = new Comparator<WaveGenome>() {

			@Override
			public int compare(WaveGenome o1, WaveGenome o2) {
				if(o1.score > o2.score)
					return -1;
				if(o1.score == o2.score)
					return 0;
				return 1;
			}
		};
		loadGenomes();
	}


	public int getRandomMove() {
		if(moves.size == 0)
			return -1;
		int move = MathUtils.random.nextInt(moves.size);
		return move;
	}

	public int getRandomSkill() {
		if(skills.size == 0)
			return -1;
		int move = MathUtils.random.nextInt(skills.size);
		return move;
	}

	private int getRandomBehavior() {
		if(behaviors.size == 0)
			return -1;
		int b = MathUtils.random.nextInt(behaviors.size);
		return b;
	}

	public SkillSet getRandomSkillSet() {
		int mv = getRandomMove();
		int skill = -1;
		int b = -1;
		if(MathUtils.randomBoolean()){
			skill = getRandomSkill();
		}
		if(MathUtils.randomBoolean()){
			b = getRandomBehavior();
		}
		SkillSet s = new SkillSet(this,mv,skill,b);
		return s;
	}

	private void nextGen() {
		System.out.println("===== NEXT GENERATION ====");
		if(genomes.size() == 0){
			System.out.println("init random pop");
			for(int i = 0; i < popSize;i++){
				int lvl = MathUtils.random(9)+1;
				int spot = MathUtils.random(9)+1;
				currentPop.add(randGenome(lvl*budgetSlice,spot));		
			}
		}else{
			int i = 0;
			for(i = 0;i < popSize*randomProp ;i++){
				int lvl = MathUtils.random(9)+1;
				int spot = MathUtils.random(9)+1;
				currentPop.add(randGenome(lvl*budgetSlice,spot));
			}
			for(;i < popSize;i++){
				System.out.println(i);
				int lvl = MathUtils.random(9)+1;
				int spot = MathUtils.random(9)+1;
				if(genomes.containsKey(lvl) && genomes.get(lvl).size > 10){
					Array<WaveGenome> gens = genomes.get(lvl);
					int g1 = MathUtils.random.nextInt((int) (gens.size*pressure));
					int g2 = MathUtils.random.nextInt((int) (gens.size*pressure));
					WaveGenome g = gens.get(g1);
					WaveGenome c = gens.get(g2);
					WaveGenome n = g.cross(c);
					System.out.println("crossed");
					n = n.mutate(mutation);
					System.out.println("mut");
					currentPop.add(n);
				}else{
					currentPop.add(randGenome(lvl,spot));
				}
			}
		}
		System.out.println(currentPop.size + " " + currentPop);
	}

	public WaveGenome getWave(float budget,int nbSpot) {
		if(SushiGame.simulate){
			if(currentPop.size == 0){
				nextGen();
			}
			WaveGenome g = currentPop.removeIndex(0);
			g.fill(nbSpot);
			return g;
		}
		int idx = (int) (budget/10);
		if(genomes.containsKey(idx) && !(genomes.get(idx).size > 0)){
			Array<WaveGenome> gens = genomes.get(idx);
			int randG = MathUtils.random.nextInt((int) (0.1*gens.size+1)); //Chose one genome from the top 10%
			WaveGenome g = gens.get(randG);
			WaveGenome m = new WaveGenome(g);
			m.fill(nbSpot);
			return g;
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

	public Array<Integer> randRepartition(int nbSpot, int size) {
		Array<Integer> pop = new Array<Integer>();
		int cnt = 0;
		for(int i = 0;i < nbSpot-1;i++){
			int nb = 0;
			if(size - cnt > 0)
				nb = MathUtils.random.nextInt(size-cnt);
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
			c.getWave(10, 2);
		}
	}
	int cnt = 0;
	public void submitWave(WaveGenome g, int score) {
		if(cnt > 100){
			saveGenomes();
			cnt = 0;
		}
		else
			cnt++;
		
		System.out.println("=====" + score +"=====");
		int idx = (int) (g.bugdet/10);
		g.setScore(score/g.bugdet);
		if(!genomes.containsKey(idx)){
			genomes.put(idx, new Array<WaveGenome>());
		}
		Array<WaveGenome> gens = genomes.get(idx);
		gens.add(g);
		gens.sort(compar);
		if(gens.size > max){
			gens.removeIndex(max);
		}
		System.out.println(idx + " " + gens.size + " best : " + gens.get(0));
	}

	public void saveGenomes() {
		System.out.println("Saving genomes");
		FileHandle file = Gdx.files.local(GenomeLibrary);
		try {
			ObjectOutputStream out = new ObjectOutputStream(file.write(false));
			out.writeInt(genomes.size());
			for (Integer i : genomes.keySet()) {
				Array<WaveGenome> g = genomes.get(i);
				out.writeInt(i);
				out.writeInt(g.size);
				for (WaveGenome gen : g) {
					gen.writeExternal(out);
				}
			}
			out.close();
		} catch (IOException e) {
			e.printStackTrace();
		}		
	}

	public void  loadGenomes(){
		FileHandle file = Gdx.files.local(GenomeLibrary);
		if(!file.exists()){
			System.out.println("No genomes file, cannot load genomes");
			return;
		}

		ObjectInputStream in = null ;
		try {
			in = new ObjectInputStream(file.read());
			int nbKey = in.readInt();
			for(int k = 0; k < nbKey ; k++){
				int budget = in.readInt();
				Array<WaveGenome> array = new Array<WaveGenome>();
				genomes.put(budget, array);
				int size = in.readInt();
				for(int i = 0; i < size ; i ++){
					WaveGenome g = new WaveGenome(this, 0);
					g.readExternal(in);
					array.add(g);
				}
				array.sort(compar);
			}
			in.close();

		} catch (IOException e) {

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}	
	}


	public BehaviorGene getBehavior(int bid) {
		if(bid == -1 )
			return null;
		if(bid >= behaviors.size)
			return behaviors.get(0);
		return behaviors.get(bid);
	}


	public SkillGene getSkill(int sid) {
		if(sid == -1) 
			return null;
		if(sid >= skills.size)
			return skills.get(0);
		return skills.get(sid);
	}


	public MoveGene getMove(int mid) {
		if(mid == -1 )
			return null;
		if(mid >= moves.size)
			return moves.get(0);
		return moves.get(mid);
	}


}
