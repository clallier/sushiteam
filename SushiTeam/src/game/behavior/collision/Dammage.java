package game.behavior.collision;

import engine.Entity;
import engine.SimulationController;
import game.message.DammageMessage;

public class Dammage extends Collision{

	private float dammage;

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		askSensor = true;
	}
	
	@Override
	protected void onCollisionBegin(int otherId) {
		Entity e = mSimController.getEntity(otherId);
		e.sendMessage(new DammageMessage(e.getId(),dammage));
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
		this.dammage = dammage;
	}

}
