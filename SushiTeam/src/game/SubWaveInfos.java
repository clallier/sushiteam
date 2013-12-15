package game;


import game.constants.Constants.MobType;

import com.badlogic.gdx.utils.ArrayMap;


public class SubWaveInfos {
	public int popSize;
	public ArrayMap<MobType, Float> mobType; // type, proba

	public SubWaveInfos(int size) {
		super();
		popSize = size;
		mobType = new ArrayMap<MobType, Float>();
	}
	
	public void add(MobType mob, Float p) {
		mobType.insert(0, mob, p);
	}
}