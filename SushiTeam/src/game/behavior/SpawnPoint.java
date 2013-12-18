package game.behavior;

import java.util.Iterator;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

import engine.Trigger;
import engine.entity.Entity;
import engine.message.PlaySound;
import game.SubWaveInfos;
import game.constants.Constants.DropType;
import game.constants.Constants.MobType;
import game.constants.Sounds;
import game.entity.WaveController;
import game.entity.mobs.Mob;
import game.factory.MobFactory;
import game.message.DammageMessage;

public class SpawnPoint extends Trigger {

	double mobPerStep;
	float speed;
	boolean init;
	Rectangle area;
	Array<MobType> toSpawn = new Array<MobType>();
	Array<Mob> spawned = new Array<Mob>();
	SubWaveInfos genome;
	WaveController waveController;
	Array<DropType> drops;

	public void init(WaveController waveController, SubWaveInfos genome, Rectangle area, Array<DropType> drops){
		this.waveController = waveController;
		this.area = area;
		this.genome = genome;
		this.drops = drops;
		this.mobPerStep = 2;
				
		// fill toSpawn with <popSize> number of MobType, randomly picked from genome.pop
		for(int i=0; i< genome.popSize; ++i) {
			Float r = MathUtils.random.nextFloat();
			
			for(int j=0;j<genome.mobType.size;++j) {
				if(r<genome.mobType.getValueAt(j)){
					this.toSpawn.add( genome.mobType.getKeyAt(j) );
					break;
				}
			}
		}
		
		init = true;
	}


	@Override
	public void run() {
		Iterator<Mob> it = spawned.iterator();
		while(it.hasNext()) {
			Entity n = it.next();
			if(n == null || n.isDead()){
				it.remove();
			}
		}

		if(!init){
			System.err.println("Warning : trigger not initialized, cannot spawn");
			return;
		}
		double r = MathUtils.random.nextFloat()*mobPerStep;
		if(r < 1){
			r = 1;
		}

		for(int i = 0; i < r;i++){
			if(toSpawn.size == 0)return;
			generateNewMob();
		}
	}


	protected void generateNewMob() {
		int x = (int) (MathUtils.random.nextInt((int) area.width)+area.x);
		int y = (int) (MathUtils.random.nextInt((int) area.height)+area.y);
		
		Mob mob = (MobFactory.create(toSpawn.pop()));
		mSimController.registerEntity(mob, x, y);

		if(MathUtils.random.nextFloat() < (1f * drops.size / genome.popSize))
			mob.createBehavior(new MobDropOnDeath(waveController,drops.pop()));

		spawned.add(mob);
	}

	public void clear(){
		for (Entity e : spawned) {
			if(e != null)
				e.destroy();
		}
		spawned.clear();
	}

	public boolean isOver() {
		return toSpawn.size == 0 && spawned.size == 0;
	}


	public int getRemaining() {
		return spawned.size;
	}


	public void killAll() {
		for (Entity e : spawned) {
			if(e != null) {
				if(e.sendMessage(new DammageMessage(e.getId(), 10, -1)));
				mSimController.sendMessage(new PlaySound(Sounds.bashHit));
			}
		}
	}




}
