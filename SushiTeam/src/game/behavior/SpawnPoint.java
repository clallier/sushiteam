package game.behavior;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.Trigger;
import game.entity.Mob;

public class SpawnPoint extends Trigger{
	Rectangle area;
	Array<String> spawns;
	int nbMob;
	float mobPerStep;
	boolean init;
	Vector2 direction;
	float speed;
	
public void init(Rectangle area,String spawn,float mobPerStep,int nbMob,Vector2 dir, float speed){
		this.area = area;
		spawns = new Array<String>();
		spawns.add(spawn);
		this.mobPerStep = mobPerStep;
		this.nbMob = nbMob;
		this.direction = dir;
		this.speed = speed;
		init = true;
	}
	
	@Override
	public void run() {
		if(!init){
			System.err.println("Warnin : trigger not initialized, cannot spawn");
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
				Entity mob = mSimController.createEntity(spawns.get(e), x, y);
				initMob(mob);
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
			b.setValues(direction.x,direction.y,speed);
		}
	}

	public boolean isOVer() {
		return nbMob <= 0;
	}
	
	
	
	
}
