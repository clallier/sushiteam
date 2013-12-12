package game.behavior;

import java.util.Iterator;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

import engine.Trigger;
import engine.entity.Entity;
import game.behavior.MobDropOnDeath.dropType;
import game.behavior.skill.Skill;
import game.constants.Constants;
import game.constants.Constants.MobType;
import game.entity.Boss;
import game.entity.Mob;
import game.entity.WaveController;
import game.factory.MobFactory;
import game.genetics.SkillSet;
import game.genetics.WaveGenome;

public class SpawnPoint extends Trigger{

	int nbMob;
	int mobs;
	double mobPerStep;
	float speed;
	boolean init;
	Rectangle area;
	Vector2 direction;
	Array<MobType> spawns = new Array<MobType>();
	Array<Entity> spawned = new Array<Entity>();
	WaveGenome genome;
	WaveController waveController;

	ObjectMap<Integer, dropType> drops = new ObjectMap<Integer, MobDropOnDeath.dropType>();

	public void init(WaveController waveController, WaveGenome genome,Rectangle area,MobType spawn,double mobPerStep,Vector2 dir, float speed,Array<dropType> drop){
		this.waveController = waveController;
		this.area = area;
		this.genome = genome;
		this.spawns.add(spawn);
		this.mobPerStep = mobPerStep;
		nbMob = genome.getRepartition(0);
		this.mobs = nbMob;
		this.direction = dir.cpy();
		this.speed = speed;
		this.init =  true;
		/*Initialize drop*/
		int i = 1;
		for (dropType d : drop) {
			int id = nbMob-i; 
			drops.put(id, d);
			i++;
		}
	}


	@Override
	public void run() {
		Iterator<Entity> it = spawned.iterator();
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
		if(Constants.simulation)
			r = nbMob;

		for(int i = 0; i < r;i++){
			if(nbMob <= 0)return;
			generateNewMob();
			nbMob--;
		}
	}


	protected void generateNewMob() {
		int e = MathUtils.random.nextInt(spawns.size);
		int x = (int) (MathUtils.random.nextInt((int) area.width)+area.x);
		int y = (int) (MathUtils.random.nextInt((int) area.height)+area.y);
		int id = mobs - nbMob;
		Mob mob = (MobFactory.create(spawns.get(e)));
		mSimController.createEntity(mob, x, y);
		mob.setFovRadius(9f);
		if(drops.containsKey(id)){
			mob.createBehavior(new MobDropOnDeath(waveController,drops.get(id)));
		}
		spawned.add(mob);	
		SkillSet genes = genome.getPopSkills(id);
		initMob(mob,genes);
	}

	protected void initMob(Entity mob,SkillSet genes) {
		if(mob instanceof Mob) {
			Mob b = (Mob)mob;
			if(mob instanceof Boss){
				b.initFsm(genes.mv,null,waveController.getWaveId());
				b.setValues(waveController, speed, direction.x, direction.y);
			}else{
				Skill s = genes.createSkill(b);
				genes.createBehavior(b);
				b.initFsm(genes.mv,s,waveController.getWaveId());
				b.setValues(waveController, speed, direction.x, direction.y);
			}
		}
	}

	public void clear(){
		for (Entity e : spawned) {
			if(e != null)
				e.destroy();
		}
		spawned.clear();
	}

	public boolean isOver() {
		return nbMob <= 0 && spawned.size == 0;
	}


	public int getRemaining() {
		return spawned.size;
	}




}
