package game.behavior.consumable;

import engine.Entity;
import engine.SimulationController;
import engine.behavior.Behavior;

public class KO extends Behavior{

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		mSimController.toggleEntity(mEntity.getId(), false);
	}
	
	@Override
	public void update(float dTime) {
	}

}
