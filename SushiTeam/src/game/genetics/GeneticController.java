package game.genetics;

import game.behavior.skill.Dodge;
import game.behavior.skill.Rally;
import game.behavior.tags.Leader;
import game.state.Charge;
import game.state.Follow;
import game.state.RandomMotion;

import java.util.Comparator;
import java.util.HashMap;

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
	public static final String GenomeLibrary = "genomes.txt";

	public GeneticController() {
		moves.add(new MoveGene(new RandomMotion(null), 1));
		//moves.add(new MoveGene(new Follow(null),2));
		//moves.add(new MoveGene(new Charge(null), 4));

		skills.add(new SkillGene(new Rally(),10));
		skills.add(new SkillGene(new Dodge(),2));

		behaviors.add(new BehaviorGene(new Leader(),4));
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
		/*
		if(Gdx.app.getType() !=ApplicationType.WebGL)
			loadGenomes();
			*/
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

	public int getRandomBehavior() {
		if(behaviors.size == 0)
			return -1;
		int b = MathUtils.random.nextInt(behaviors.size);
		return b;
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
					WaveGenome n = g.cross(c, this);
					System.out.println("crossed");
					n = n.mutate(mutation,this);
					System.out.println("mut");
					currentPop.add(n);
				}else{
					currentPop.add(randGenome(lvl,spot));
				}
			}
		}
		System.out.println(currentPop.size + " " + currentPop);
	}
/*
	public WaveGenome getWave(float budget,int nbSpot) {
		if(Constants.simulation){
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
			WaveGenome m = new WaveGenome();
			m.fill(nbSpot);
			return g;
		}else{
			return randGenome(budget,nbSpot);
		}
	}
*/
	public WaveGenome getWave(float budget,int nbSpot) {			
		/*
		return debugRandGenome(budget,nbSpot);
		/*/
		return randGenome(budget,nbSpot);
		//*/
	}

	private WaveGenome debugRandGenome(float budget,int nbSpot) {
		if(currentPop.size != 0)
			return new WaveGenome();
		
		WaveGenome g = new WaveGenome();
		g.init(budget);
		
		g.createRandomSkillSet(this, g);
		g.createRandomSkillSet(this, g);
		
		g.randRepartition(nbSpot);
		currentPop.add(g);
		return g;
	}


	private WaveGenome randGenome(float budget,int nbSpot) {
		WaveGenome g = new WaveGenome();
		g.init(budget);
		
		while (budget >= 0){
			budget -= g.createRandomSkillSet(this, g);
		}
		
		g.randRepartition(nbSpot);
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
			//saveGenomes();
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

	/*
	public void saveGenomes() {
		System.out.println("Saving genomes");
//		Preferences prefs = Gdx.app.getPreferences(GenomeLibrary);
//		Json json = new Json();
//		json.addClassTag("WaveGenome", WaveGenome.class);
//		json.addClassTag("SkillSet", SkillSetInfo.class);
//		prefs.putString("genomes", json.toJson(genomes));
//		prefs.flush();
	}

	@SuppressWarnings("unchecked")
	public void  loadGenomes(){
		System.out.println("Loading genomes");
//		Preferences prefs = Gdx.app.getPreferences(GenomeLibrary);
//		Json json = new Json();
//		json.addClassTag("WaveGenome", WaveGenome.class);
//		json.addClassTag("SkillSet", SkillSetInfo.class);
//		String g = prefs.getString("genomes");
//		
//		if(!g.isEmpty()) {
//			genomes = json.fromJson(genomes.getClass(), g);
//			initGenomes();
//		}
	}
	
	


	private void initGenomes() {
		//initSkills des skillset
		for( Array<WaveGenome> g :genomes.values())
			for(WaveGenome w : g) {
				for (int i=0; i<w.popInfos.size; ++i) {
					SkillSetInfo setInfo = w.popInfos.get(i);
					SkillSet set = new SkillSet();
					set.initSkills(this, setInfo);
					w.popSkills.add(set);
				}
			}
	}
*/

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


	public WaveGenome getBossWave(float computeBudget, int i) {
		// TODO
		return null;
	}
}
