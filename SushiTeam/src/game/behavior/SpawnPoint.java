package game.behavior;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.Trigger;
import game.behavior.skill.Skill;
import game.entity.Mob;
import game.genetics.SkillSet;
import game.genetics.WaveGenome;

public class SpawnPoint extends Trigger{
	Rectangle area;
	Array<String> spawns;
	int nbMob;
	int mobs;
	int offset;
	float mobPerStep;
	boolean init;
	Vector2 direction;
	float speed;
	WaveGenome genome;

	public void init(WaveGenome genome,int offset,int nbMob,Rectangle area,String spawn,float mobPerStep,Vector2 dir, float speed){
		System.out.println("wave " + genome + " off " + offset + " nb " + nbMob);
		this.area = area;
		this.offset = offset;
		this.genome = genome;
		this.spawns = new Array<String>();
		this.spawns.add(spawn);
		this.mobPerStep = mobPerStep;
		this.nbMob = nbMob;
		this.mobs = nbMob;
		this.direction = dir;
		this.speed = speed;
		this.init = true;
		
	}
	

	@Override
	public void run() {
		if(!init){
			System.err.println("Warning : trigger not initialized, cannot spawn");
			return;
		}
		float r = MathUtils.random.nextFloat()*2*mobPerStep;
		for(int i = 0; i < r;i++){
			if(nbMob <= 0)
				return;
			int e = MathUtils.random.nextInt(spawns.size);
			int x = (int) (MathUtils.random.nextInt((int) area.width)+area.x);
			int y = (int) (MathUtils.random.nextInt((int) area.height)+area.y);
			try {
				int id = mobs - nbMob;
				Mob mob = mSimController.createEntity(spawns.get(e), x, y);
				initMob(mob);
				SkillSet genes = genome.pop.get(offset + id);
				Skill s = genes.createSkill(mob);
				genes.createBehavior(mob);
				mob.initFsm(genes.mv,s);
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

	protected void initMob(Entity mob) {
		if(mob instanceof Mob) {
			Mob b = (Mob)mob;
			b.setValues(speed);
		}
	}

	public boolean isOVer() {
		return nbMob <= 0;
	}




}
