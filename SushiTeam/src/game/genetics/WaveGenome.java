package game.genetics;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.OrderedMap;


public class WaveGenome implements Comparable<WaveGenome> /*, Json.Serializable */ {
	//public Array<SkillSetInfo> popInfos;
	protected Array<SkillSet> popSkills;
	protected Array<Integer> repartition;
	public float score;
	public float bugdet;

	@Override
	public int compareTo(WaveGenome o) {
		if(score < o.score)
			return -1;
		else
			return 1;
	}

	public WaveGenome() {
		super();
		//popInfos = new Array<SkillSetInfo>();
		popSkills = new Array<SkillSet>();
		repartition = new Array<Integer>();
	}

	public void init(float bugdet) {
		this.bugdet = bugdet;
	}

	public void init(float bugdet, Array<SkillSet> pop, Array<Integer> repartition) {
		this.bugdet = bugdet;
		this.popSkills = pop;
		this.repartition = repartition;
	}

	public WaveGenome mutate(float factor, GeneticController g){
		// copy the current WaveGenome
		WaveGenome gen = new WaveGenome();
		gen.init(factor, popSkills, repartition);
		
		// remove a part (given by factor) of popInfos 
		for(int i = 0 ; i < gen.popSkills.size*factor;i++){
			int k = MathUtils.random.nextInt(gen.popSkills.size);
			gen.popSkills.removeIndex(k);
		}
		
		// get the actual cost of the new WaveGenome
		float cost = gen.computeCost();
		
		// add new random skill sets in order to fit the max cost  
		while(cost < gen.bugdet){
			System.out.println(cost +" < " + gen.bugdet);
			cost += createRandomSkillSet(g, gen);
		}
		
		// set the new repartition of the new WaveGenome
		gen.randRepartition(repartition.size);
		if(gen.popSkills.size == 0)
			System.out.println();
		
		return gen;
	}

	public WaveGenome cross(WaveGenome gen, GeneticController g){
		float cost = 0;

		// create the child WaveGenome
		WaveGenome cross = new WaveGenome();
		cross.init(bugdet);
		
		// add new random skill sets (based on parent ones) in order to fit the max cost
		while(cost < bugdet){
			int i;	
			//SkillSetInfo sInfos = new SkillSetInfo();
			SkillSet sSet = new SkillSet();
			
			// Take from "father"
			if(MathUtils.random.nextBoolean()){
				i = MathUtils.random.nextInt(popSkills.size);
				sSet.init(g, popSkills.get(i));
			}	
			
			// Take from "mother"			
			else{
				i = MathUtils.random.nextInt(gen.popSkills.size);
				sSet.init(g, gen.popSkills.get(i));
			}
			
			// add to child
			cross.popSkills.add(sSet);
			cost+=sSet.getCost();
		}
		
		// cross repartition on child
		crossRepartition(gen,cross);
		
		if(cross.popSkills.size == 0)
			System.out.println();
		return cross;
	}

	private void crossRepartition(WaveGenome gen, WaveGenome cross) {
		int cnt = 0;
		int i = 0;
		while (cnt < cross.popSkills.size){
			int c = 0;
			
			// take c from "father" (this) or child (cross)
			if(MathUtils.random.nextBoolean() || gen.repartition.size <= i){
				if(repartition.size <= i){
					c = cross.popSkills.size;
				}else
					c = repartition.get(i);
			}
			// take c from "mother" (gen)
			else{
				c = gen.repartition.get(i);
			}
			i++;
			if(cnt + c > cross.popSkills.size)
				c = cross.popSkills.size-cnt;
			cnt += c;
			
			// add c to child
			cross.repartition.add(c);
		}
	}
	
	protected float createRandomSkillSet(GeneticController g, WaveGenome gen) {
		SkillSet set = new SkillSet();
		set.initRandom(g);
		gen.popSkills.add(set);
		return set.getCost();
	}

	public void randRepartition(int nbSpot) {
		repartition.clear();
		int cnt = 0;
		int size = popSkills.size;
		
		for(int i = 0;i < nbSpot-1;i++){
			int nb = 0;
			if(size - cnt > 0)
				nb = MathUtils.random.nextInt(size-cnt);
			repartition.add(nb);
			cnt += nb;
		}
		
		repartition.add(size-cnt);
	}
	
	/*
	private SkillSetInfo newSkillSet(int mv, int skill, int b) {
		//SkillSetInfo sInfos = new SkillSetInfo();
		sInfos.init(mv,skill,b);
		return sInfos;
	}
	*/

	public void fill(int nbSpot) {
		for(int i = repartition.size;i < nbSpot;i++){
			repartition.add(0);
		}
	}

	private float computeCost() {
		float cost = 0;
		for (SkillSet set : popSkills) {
			cost+=set.getCost();
		}
		return cost;
	}

	public void setScore(float score) {
		this.score = score;
	}
	
	public float getBugdet() {
		return bugdet;
	}

	public void setBugdet(int bugdet) {
		this.bugdet = bugdet;
	}

	public int getRepartition(int i) {
		if(i<repartition.size)
			return repartition.get(i);
		else return -1;
	}

	public SkillSet getPopSkills(int i) {
		if(i<popSkills.size)
			return popSkills.get(i);
		else return new SkillSet();
	}

	@Override
	public String toString() {
		String s = "b " + bugdet +" s " + score;
		return s;
	}

	/*
	@Override
	public void write(Json json) {
//		json.writeValue("score", score);
//		json.writeValue("budget", bugdet);
//		json.writeValue("repartition", repartition);
//		json.writeValue("population", popInfos);
	}

	@SuppressWarnings("unchecked")
	@Override
	public void read(Json json, OrderedMap<String, Object> jsonData) {
//		score = (Float) jsonData.get("score");
//		bugdet = (Float) jsonData.get("budget");
//		repartition = (Array<Integer>) jsonData.get("repartition");
//		Array<Object> jsonArray = (Array<Object>) jsonData.get("population");
//		for (Object object : jsonArray) {
//			SkillSetInfo i = new SkillSetInfo();
//			i.read(json, (OrderedMap<String, Object>) object);
//			popInfos.add(i);
//		}
	}
	*/
}
