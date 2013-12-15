package game.behavior.tags;

import engine.SimulationController;
import engine.entity.Entity;
import game.constants.Constants;
import game.entity.mobs.Mob;


public class LeaderBehavior extends Tag{

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		Mob m = (Mob) entity;
		m.getDammage().setValues(Constants.leaderHP, 0);
		
	}

}
