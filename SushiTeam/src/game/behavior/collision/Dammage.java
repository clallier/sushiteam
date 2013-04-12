package game.behavior.collision;

import engine.Entity;
import game.entity.Mob;

public class Dammage extends Collision{

	@Override
	protected void onCollision(int otherId) {
		Entity e = mSimController.getEntity(otherId);
		if(e instanceof Mob)
			mSimController.removeEntity(otherId);		
	}

	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub
	}

}
