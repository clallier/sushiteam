package game.behavior;

import java.util.Iterator;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.Trigger;
import game.SushiGame;
import game.behavior.skill.Skill;
import game.entity.Mob;
import game.genetics.SkillSet;
import game.genetics.WaveGenome;

public class SpawnPoint extends Trigger{
	int nbMob;
	int mobs;
	int offset;
	float mobPerStep;
	float speed;
	boolean init;
	Rectangle area;
	Vector2 direction;
	Array<String> spawns = new Array<String>();
	Array<Entity> spawned = new Array<Entity>();
	WaveGenome genome;

	public void init(WaveGenome genome,int offset,int nbMob,Rectangle area,String spawn,float mobPerStep,Vector2 dir, float speed){
		this.area = area;
		this.offset = offset;
		this.genome = genome;
		this.spawns.add(spawn);
		this.mobPerStep = mobPerStep;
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
		
		System.out.println("currently spawned " + spawned.size);
		
		if(!init){
			System.err.println("Warning : trigger not initialized, cannot spawn");
			return;
		}
		float r = MathUtils.random.nextFloat()*2*mobPerStep;
		if(SushiGame.simulate)
			r = nbMob;
		for(int i = 0; i < r;i++){
			if(nbMob <= 0)
				return;
			int e = MathUtils.random.nextInt(spawns.size);
			int x = (int) (MathUtils.random.nextInt((int) area.width)+area.x);
			int y = (int) (MathUtils.random.nextInt((int) area.height)+area.y);
			try {
				int id = mobs - nbMob;
				Mob mob = mSimController.createEntity(spawns.get(e), x, y);
				spawned.add(mob);	
				SkillSet genes = genome.pop.get(offset + id);
				initMob(mob,genes);
				nbMob--;
			} catch (InstantiationException e1) {
				e1.printStackTrace();
			} catch (IllegalAccessException e1) {
				e1.printStackTrace();
			} catch (ClassNotFoundException e1) {
				e1.printStackTrace();
			}
		}
	}

	protected void initMob(Entity mob,SkillSet genes) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		if(mob instanceof Mob) {
			Mob b = (Mob)mob;
			Skill s = genes.createSkill(b);
			genes.createBehavior(b);
			b.initFsm(genes.mv,s);
			b.setValues(speed,direction.x,direction.y);
		}
	}
	
	void clear(){
		for (Entity e : spawned) {
			if(e != null)
			mSimController.removeEntity(e.getId());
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
