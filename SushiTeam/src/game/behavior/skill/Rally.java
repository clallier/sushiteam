package game.behavior.skill;

import engine.SimulationController;
import engine.entity.Entity;
import game.behavior.collision.FOV;
import game.entity.RallyPoint;
import game.entity.mobs.Mob;

public class Rally extends Skill{
	FOV fov;
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		cooldown = 10000;
		Mob m = (Mob) entity;
		fov = m.fov;
	}

	@Override
	protected void execute() {
		Entity e = mSimController.createEntity(new RallyPoint(), 0, 0);
		Entity tar = mSimController.getEntity(fov.getFirstTarget());
		if(tar != null){
			e.getBody().setTransform(tar.getBody().getPosition(), mEntity.getAngle());
		}
	}

	@Override
	protected void end() {

	}

}
