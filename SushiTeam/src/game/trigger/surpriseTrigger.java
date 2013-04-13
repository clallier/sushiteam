package game.trigger;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.Trigger;
import game.entity.Mob;

public class surpriseTrigger extends Trigger {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=0; i<4; ++i) {
			try {
				Vector2 p = getSpawnPos(i);
				mSimController.createEntity(Mob.class.getName(), (int)p.x,(int) p.y);
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			

		}
	}

	private Vector2 getSpawnPos(int i) {
		int v = MathUtils.random(60);
		switch(i%4){
		case 0:
			return new Vector2(10,v+10); 
		case 1:
			return new Vector2(v+10,10); 
		case 2:
			return new Vector2(70,v+10);
		case 3:
			return new Vector2(v+10,70);
		}
		return null;
	}

}
