package game.behavior.collision;

import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationController;

public class Drop extends Explode{

	Array<String> entitiesToDrop;
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		entitiesToDrop = new Array<String>();
	}

	
	@Override
	protected void explode() {
		try {
			for (String s : entitiesToDrop) {
				Entity e = mSimController.createEntity(s, 0, 0);
				e.getBody().setTransform(mEntity.getBody().getPosition(), mEntity.getBody().getAngle());
			}
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public void addDrop(String name) {
		entitiesToDrop.add(name);
	}

}
