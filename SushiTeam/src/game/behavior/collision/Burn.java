package game.behavior.collision;

import engine.SimulationController;
import engine.behavior.tools.Collision;
import engine.entity.Entity;
import game.behavior.Dammageable;

public class Burn extends Collision {

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		askSensor = false;
		
	}

	@Override
	protected void onCollisionBegin(int otherId) {
		Entity other = mSimController.getEntity(otherId);
		if(!other.hasBehaviour(Burning.class)&& other.hasBehaviour(Dammageable.class)){
			other.createBehavior(new Burning());
			other.createBehavior(new Burning());
		}
	}

	@Override
	protected void onCollisionEnd(int otherId) {
	}

	@Override
	public void update(float dTime) {
	}

}
