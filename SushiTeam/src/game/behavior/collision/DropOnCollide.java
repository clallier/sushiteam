package game.behavior.collision;

import com.badlogic.gdx.utils.Array;

import engine.SimulationController;
import engine.entity.Entity;

public class DropOnCollide extends Explode{

	public DropOnCollide(Entity src) {
		super(src);
	}

	Array<Entity> entitiesToDrop;
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		entitiesToDrop = new Array<Entity>();
	}

	
	@Override
	protected void explode() {
		for (Entity s : entitiesToDrop) {
			Entity e = mSimController.createEntity(s, 0, 0);
			e.getBody().setTransform(mEntity.getBody().getPosition(), mEntity.getAngle());
		}
	}

	public void addDrop(Entity name) {
		entitiesToDrop.add(name);
	}

}
