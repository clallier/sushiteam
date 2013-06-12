package game.behavior.tags;

import engine.SimulationController;
import engine.entity.Entity;

public class KO extends Tag{

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		mSimController.toggleEntity(mEntity.getId(), false);
	}


}
