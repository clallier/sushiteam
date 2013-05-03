package game.genetics;
import game.behavior.skill.Dodge;
import game.behavior.skill.Rally;
import game.behavior.tags.Leader;
import game.state.Charge;
import game.state.Follow;
import game.state.Seeking;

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
	Comparator<WaveGenome> compar;
	public HashMap<Integer,Array<WaveGenome>> genomes = new HashMap<Integer,Array<WaveGenome>>();
	public int max = 1000;
	public static final String GenomeLibrary = "genomes";

	public GeneticController() {
		moves.add(new MoveGene(new Seeking(), 1));
		moves.add(new MoveGene(new Follow(),2));
		moves.add(new MoveGene(new Charge(), 4));

		skills.add(new SkillGene(Rally.class.getName(),10));
		skills.add(new SkillGene(Dodge.class.getName(),2));

		behaviors.add(new BehaviorGene(Leader.class.getName(),4));
		compar = new Comparator<WaveGenome>() {

			@Override
			public int compare(WaveGenome o1, WaveGenome o2) {
				if(o1.score >= o2.score)
					return -1;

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



	public WaveGenome getWave(float budget,int nbSpot) {
		int idx = (int) (budget/10);
		if(genomes.containsKey(idx) && !(genomes.get(idx).size > 0)){
			Array<WaveGenome> gens = genomes.get(idx);
			int randG = MathUtils.random.nextInt((int) (0.1*gens.size+1)); //Chose one genome from the top 10%
			WaveGenome g = gens.get(randG).mutate(0.1f); //10% mutation
			int cross = MathUtils.random.nextInt(gens.size); //Cross it with anybody
			g = g.cross(gens.get(cross));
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
		if(bid == -1 || bid >= behaviors.size)
			return null;
		return behaviors.get(bid);
	}


	public SkillGene getSkill(int sid) {
		if(sid == -1 ||sid >= skills.size)
			return null;
		return skills.get(sid);
	}


	public MoveGene getMove(int mid) {
		if(mid == -1 || mid >= moves.size)
			return null;
		return moves.get(mid);
	}


}
