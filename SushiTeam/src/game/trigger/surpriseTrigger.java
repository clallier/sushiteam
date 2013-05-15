package game.trigger;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.Trigger;
import game.entity.Mob;

public class surpriseTrigger extends Trigger {

	@Override
	public void run() {
		for(int i=0; i<1; ++i) {
			Vector2 p = getSpawnPos(i);
			mSimController.createEntity(new Mob(), (int)p.x,(int) p.y);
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
