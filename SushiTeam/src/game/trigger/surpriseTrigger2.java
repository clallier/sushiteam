package game.trigger;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.Trigger;
import game.Ammo.AmmoType;
import game.entity.boxes.AmmoBoxes;

public class surpriseTrigger2 extends Trigger {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=0; i<1; ++i) {
			try {
				Vector2 p = getSpawnPos(i);
				AmmoBoxes b = mSimController.createEntity(AmmoBoxes.class.getName(), (int)p.x,(int) p.y);
				b.setAmmo(AmmoType.Rocket);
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
		int x = MathUtils.random(60) + 10;
		int y = MathUtils.random(60) + 10;
		return new Vector2(x,y); 
	}

}
