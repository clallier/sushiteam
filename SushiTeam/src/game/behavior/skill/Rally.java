package game.behavior.skill;

import engine.Entity;
import engine.SimulationController;
import game.behavior.collision.FOV;
import game.entity.Mob;
import game.entity.RallyPoint;

import com.badlogic.gdx.graphics.Color;

public class Rally extends Skill{
	FOV fov;
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		cooldown = 10000;
		entity.getRenderer().setColor(Color.BLUE);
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
