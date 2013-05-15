package game.behavior.skill;

import engine.Entity;
import engine.SimulationController;
import game.entity.RallyPoint;

public class Rally extends Skill{

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		cooldown = 10000;
	}

	@Override
	protected void execute() {
		Entity e = mSimController.createEntity(new RallyPoint(), 0, 0);
		e.getBody().setTransform(mEntity.getBody().getPosition(), mEntity.getBody().getAngle());
	}

	@Override
	protected void end() {

	}

}
