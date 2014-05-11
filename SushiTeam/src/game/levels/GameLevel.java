package game.levels;
import engine.Trigger;
import engine.tileMap.ArrayGrid;
import game.constants.Constants.Condition;
import game.constants.Constants.DropType;
import game.constants.Constants.Environment;
import game.constants.Constants.LightColor;
import game.constants.Constants.WaveType;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectIntMap.Entry;

/**
 * Represent a game level
 * Used by the SimulationController to store the current level
 * @author Godjam
 * 
 * A level is :
 * 0) An intro phrase : giving the order to the player or the actual wave count (could be null)
 * 1) A set of waves, each wave is defined by a type (what kind of enemies) plus a number of enemies by wave  
 * 2) A reward when the level is finished (ex weapon), could be null
 * 3) A small rewards set (choosen randomly) used as loot after mob's death, could be null
 * 4) A victory condition (clean all the waves, survive for 2 minutes, catch the flag, etc)
 * 5) The level map, witch inform of :
 *      * map size				
 *      * none					// = 0
 *      * indestructible walls	// = 1
 *      * indes obstacles 		// = 2
 *      * deployed barricades 	// = 3
 *      * spawn points 			// = 4
 * 		* the drop zone 		// = 5
 *      * triggers zones		// = 6+ (TODO)
 */
public abstract class GameLevel {
	
	// sub waves helper
	protected class SubWaveArray extends Array<Entry<WaveType>> {}
	
	protected int waveCount;
	protected Array<SubWaveArray> waves; 			// type of subwave + number of mob in each subwave
	protected Array<DropType> rewards; 				// rewards at the end of each wave (could be empty) 
	protected Array<Array<DropType>> loots;			// randomly chosen rewards at mob's death(could be empty)
	protected String intro;
	protected DropType levelReward;					// reward at the end of the level (could be empty) 
	protected Condition victoryCondition;			// victory condition 
	protected Array<Condition> loseConditions;		// loose conditions
	protected ArrayGrid<Integer> blocks;			// the actual 2d level
	protected SubWaveArray buffer;					// internal subwave array buffer 
	protected Environment environment;				// environment (textures set)
	protected LightColor light;						// the global "sun" color 
	protected boolean hasPlayerTorchlight; 			// true if the player should have a torchlight
	protected Array<Trigger> triggers;				// some additionnal triggers (ex the kraken)
	
	public GameLevel(String intro, Environment environment, LightColor globalLight, boolean hasPlayerTorchlight, int[][] map) {
		this.intro = intro;
		this.environment = environment;
		this.light = globalLight;
		this.hasPlayerTorchlight = hasPlayerTorchlight;
		setMap(map);
		this.waveCount = 0;
		this.waves = new Array<SubWaveArray>();
		this.rewards = new Array<DropType>();
		this.loots = new Array<Array<DropType>>();
		this.victoryCondition = null;
		this.loseConditions = new Array<Condition>();
		this.loseConditions.add(Condition.PlayerActiveCondition);
		this.levelReward = DropType.none;
		this.triggers = new Array<Trigger>();
	}

	protected void setGridValue(int x, int y, int value) {
		blocks.add(value, y, x);
	}
	
	protected void addSubWave(int count, WaveType wave, DropType reward, DropType[] loots) {
		
		Entry<WaveType> v = new Entry<WaveType>();
		if(wave != null) 	v.key = wave;
		else 				v.key = WaveType.empty;
			
		v.value = count;
		this.buffer.add(v);
	
		if(reward != null)
			this.rewards.add(reward);
		else this.rewards.add(DropType.none);
		
		if(loots != null)
			this.loots.add(new Array<DropType>(loots));
		else this.loots.add(new Array<DropType>(new DropType[]{DropType.none}));
	}
	
	protected void beginWave() {
		if(buffer != null)
			buffer = null;
		buffer = new SubWaveArray();
	}
	
	protected void endWave() {
		waves.add(buffer);
		buffer = null;
		waveCount++;
	}

	public Array<DropType> loots(int id) {
		return loots.get(id);
	}

	public DropType reward(int id) {
		if(id>=0 && id<rewards.size)
			return rewards.get(id);
		else return DropType.none;
	}

	public WaveType getSubWaveType(int waveId, int subWaveId) {
		SubWaveArray subWaves = null;
		WaveType type = null;
		
		if(waveId < waves.size)	subWaves = waves.get(waveId);
		if(subWaves != null && subWaveId < subWaves.size) 
			type = subWaves.get(subWaveId).key;
		
		return type;
	}

	public int getSubWaveToSpawnCount(int waveId, int subWaveId) {
		SubWaveArray subWaves = null;
		int count = 0;
		
		if(waveId < waves.size)	subWaves = waves.get(waveId);
		if(subWaves != null && subWaveId < subWaves.size) 
			count = subWaves.get(subWaveId).value;
		
		return count;
	}

	public boolean isBoss(int waveId) {
		SubWaveArray subWaves = null;
		Boolean isBoss = false;
		
		if(waveId < waves.size)	subWaves = waves.get(waveId);
		if(subWaves != null){
			for(Entry<WaveType>e : subWaves)
				if(e.key == WaveType.BossWave)
					isBoss = true;
		}
		return isBoss;
	}
	
	private void setMap(int[][] map) {
		int h = map.length;
		int w = (h>0)?map[0].length:0;
		
		blocks = new ArrayGrid<Integer>(w, h);
		
		for(int i=0; i<w; ++i) {
			for(int j=0; j<h; ++j) {
				int k = h-1-j; 
				blocks.add(map[k][i], j, i);
			}
		}
	}
	
	protected void setVictoryCondition(Condition victoryCondition, DropType victoryReward) {
		this.victoryCondition = victoryCondition;
		this.levelReward = victoryReward;
	}

	public Condition getVictoryCondition() {
		return victoryCondition;
	}
	
	public ArrayGrid<Integer> getMap() {
		return blocks;
	}

	public int getWaveCount() {
		return waves.size;
	}

	public DropType levelReward() {
		return levelReward;
	}

	public Environment getEnvironment() {
		return environment;
	}
	
	public LightColor getLightColor() {
		return light;
	}

	public boolean hasPlayerTorchlight() {
		return hasPlayerTorchlight;
	}

	protected void addLoseCondition(Condition cdt) {
		loseConditions.add(cdt);
	}

	public Array<Condition> getLoseConditions() {
		return loseConditions;
	}
	
	public void addTrigger(Trigger trigger) {
		triggers.add(trigger);
	}
	
	public Array<Trigger> getTriggers() {
		return triggers;
	}
}
