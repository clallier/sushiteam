package game.behavior.collision;

import engine.Entity;
import game.entity.Mob;

public class Dammage extends Collision{

	@Override
	protected void onCollisionBegin(int otherId) {
		Entity e = mSimController.getEntity(otherId);
		if(e instanceof Mob)
			mSimController.removeEntity(otherId);		
	}

	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		// TODO Auto-generated method stub
	}

	public void setDammage(float dammage) {
		// TODO Auto-generated method stub
		
	}

}
