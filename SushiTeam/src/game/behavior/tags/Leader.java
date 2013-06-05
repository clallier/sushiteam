package game.behavior.tags;

import engine.Entity;
import engine.SimulationController;
import game.Constants;
import game.entity.Mob;


public class Leader extends Tag{

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		Mob m = (Mob) entity;
		m.getDammage().setValues(Constants.leaderHP, 0);
	}

}
