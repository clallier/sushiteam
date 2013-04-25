package game.behavior.collision;

import engine.Entity;
import game.message.DammageMessage;

public class Dammage extends Collision{

	@Override
	protected void onCollisionBegin(int otherId) {
		Entity e = mSimController.getEntity(otherId);
		e.sendMessage(new DammageMessage(e.getId(), 1.f));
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
