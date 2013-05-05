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

	public WaveGenome(WaveGenome w) {
		this.bugdet = w.bugdet;
		this.g = w.g;
		this.repartition = w.repartition;
		for (SkillSet  s : w.pop) {
			pop.add(new SkillSet(w.g, s.mId, s.sId, s.bId));
		}
	}

	public WaveGenome mutate(float factor){
		WaveGenome gen = new WaveGenome(this);
		for(int i = 0 ; i < gen.pop.size*factor;i++){
			int k = MathUtils.random.nextInt(gen.pop.size);
			gen.pop.removeIndex(k);
		}
		float cost = gen.computeCost();
		while(cost < gen.bugdet){
			System.out.println(cost +" < " + gen.bugdet);
			SkillSet genes = g.getRandomSkillSet();
			gen.pop.add(genes);
			cost += genes.getCost();
		}
		gen.repartition = g.randRepartition(repartition.size, gen.pop.size);
		if(gen.pop.size == 0)
			System.out.println();
		return gen;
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
			int mid,sid,bid;
			SkillSet s = null;
			if(MathUtils.random.nextBoolean()){
				//First genome
				int i = MathUtils.random.nextInt(pop.size);
				 s = pop.get(i);
				
			}else{
				//Second genome
				int i = MathUtils.random.nextInt(gen.pop.size);
				s = gen.pop.get(i);
				cross.pop.add(gen.pop.get(i));
			}
			mid = s.mId;
			sid = s.sId;
			bid = s.bId;
			SkillSet set = new SkillSet(g, mid, sid, bid);
			cross.pop.add(set);
			cost+=s.getCost();
		}
		crossRepartition(gen,cross);
		if(cross.pop.size == 0)
			System.out.println();
		return cross;
	}



	private void crossRepartition(WaveGenome gen, WaveGenome cross) {
		int cnt = 0;
		int i = 0;
		while (cnt < cross.pop.size){
			int c = 0;
			if(MathUtils.random.nextBoolean() || gen.repartition.size <= i){
				if(repartition.size <= i){
					c = cross.pop.size;
				}else
					c = repartition.get(i);
			}else{
				c = gen.repartition.get(i);
			}
			i++;
			if(cnt + c > cross.pop.size)
				c = cross.pop.size-cnt;
			cnt += c;
			cross.repartition.add(c);
		}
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

	public void fill(int nbSpot) {
		for(int i = repartition.size;i < nbSpot;i++){
			repartition.add(0);
		}
	}


}
