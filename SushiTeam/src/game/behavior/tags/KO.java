package game.behavior.tags;

import engine.Entity;
import engine.SimulationController;

public class KO extends Tag{

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		mSimController.toggleEntity(mEntity.getId(), false);
	}


}
