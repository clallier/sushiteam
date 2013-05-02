package game.genetics;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;


public class WaveGenome implements Comparable<WaveGenome> ,Externalizable{
	public GeneticController g;
	public Array<SkillSet> pop = new Array<SkillSet>();
	public Array<Integer> repartition = new Array<Integer>();
	public float score;
	public float bugdet;

	public void setScore(float score) {
		this.score = score;
	}
	
	public WaveGenome(GeneticController g, float bugdet) {
		super();
		this.g = g;
		this.bugdet = bugdet;
	}

	public WaveGenome(GeneticController g, float bugdet,
			Array<SkillSet> pop, Array<Integer> repartition) {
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
			SkillSet genes = g.getRandomSkillSet();
			pop.add(genes);
		}
		return this;
	}

	private float computeCost() {
		float cost = 0;
		for (SkillSet set : pop) {
			cost+=set.getCost();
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
		String s = "b " + bugdet +" s " + score;
		
//		for (Integer i : repartition) {
//			s += i + " " ;
//		}
//		s += "\n";
//
//		int i = 0;
//		for (SkillSet set : pop) {
//			s += i + " : ";
//			s += set.toString();
//			s += "\n";
//			i++;
//		}
		return s;
	}

	@Override
	public void readExternal(ObjectInput in) throws IOException,
			ClassNotFoundException {
		score = in.readFloat();
		bugdet = in.readFloat();
		int nbRep = in.readInt();
		for(int i = 0;i < nbRep;i++){
			repartition.add(in.readInt());
		}
		int nbPop = in.readInt();
		for(int i = 0; i< nbPop;i++){
			SkillSet s = new SkillSet(g, -1, -1, -1);
			s.readExternal(in);
			pop.add(s);
		}
		
	}

	@Override
	public void writeExternal(ObjectOutput out) throws IOException {
		out.writeFloat(score);
		out.writeFloat(bugdet);
		out.writeInt(repartition.size);
		for (Integer i : repartition) {
			out.writeInt(i);
		}
		out.writeInt(pop.size);
		for (SkillSet s : pop) {
			s.writeExternal(out);
		}
	}


}
