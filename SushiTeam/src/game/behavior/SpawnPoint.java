package game.behavior;

import java.util.Iterator;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.Trigger;
import game.Ammo.AmmoType;
import game.Constants;
import game.Constants.MobDrop;
import game.behavior.skill.Skill;
import game.behavior.stim.SpecialModeStim;
import game.behavior.stim.SpeedStim;
import game.entity.Hero;
import game.entity.Mob;
import game.entity.WaveController;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.LifeBox;
import game.entity.boxes.StimBox;
import game.factory.MobFactory;
import game.genetics.SkillSet;
import game.genetics.WaveGenome;

public class SpawnPoint extends Trigger{

	int nbMob;
	int mobs;
	int offset;
	double mobPerStep;
	float speed;
	boolean init;
	Rectangle area;
	Vector2 direction;
	Array<MobDrop> spawns = new Array<MobDrop>();
	Array<Entity> spawned = new Array<Entity>();
	WaveGenome genome;
	WaveController waveController;

	public void init(WaveController waveController, WaveGenome genome,int offset,int nbMob,Rectangle area,MobDrop spawn,double d,Vector2 dir, float speed){
		this.waveController = waveController;
		this.area = area;
		this.offset = offset;
		this.genome = genome;
		this.spawns.add(spawn);
		this.mobPerStep = d;
		this.nbMob = nbMob;
		this.mobs = nbMob;
		this.direction = dir.cpy();
		this.speed = speed;
		this.init =  true;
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
			if(MathUtils.random.nextFloat() > r)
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
		Mob mob = (Mob) mSimController.createEntity(MobFactory.create(spawns.get(e)), x, y);
		if(MathUtils.random.nextFloat() <= Constants.mobDrop){
			DropOnDeath drop = (DropOnDeath) mob.createBehavior(new DropOnDeath());
			int player = MathUtils.random.nextInt(mSimController.getPlayers().size);
			Hero h = (Hero) mSimController.getPlayers().get(player);

			if(MathUtils.randomBoolean() && h.getPrimary() != null){
				//Drop ammo
				AmmoBox ammo = new AmmoBox();
				if(h.getPrimary() != null){
					ammo.setAmmo(h.getPrimary().getAmmo().getType());
				}else{
					ammo.setAmmo(AmmoType.Bullet);
				}
				drop.addDrop(ammo);
			}else
				if(MathUtils.randomBoolean()){
					//Drop life
					LifeBox l = new LifeBox();
					drop.addDrop(l);
				}else{
					//Drop stim
					StimBox s = new StimBox();
					if(MathUtils.randomBoolean())
						s.setStim(new SpeedStim());
					else
					s.setStim(new SpecialModeStim());
					drop.addDrop(s);
				}
		}
		
		spawned.add(mob);	
		SkillSet genes = genome.getPopSkills(offset + id);
		initMob(mob,genes);
	}

	protected void initMob(Entity mob,SkillSet genes) {
		if(mob instanceof Mob) {
			Mob b = (Mob)mob;
			Skill s = genes.createSkill(b);
			genes.createBehavior(b);
			b.initFsm(genes.mv,s,waveController.getWaveId());
			b.setValues(waveController, speed, direction.x, direction.y);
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
