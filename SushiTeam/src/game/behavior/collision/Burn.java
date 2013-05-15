package game.behavior.collision;

import com.badlogic.gdx.graphics.Color;

import engine.Entity;
import engine.SimulationController;

public class Burn extends Collision {

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		if(mEntity.getRenderer() != null)
			mEntity.getRenderer().setColor(Color.RED);
		askSensor = false;
	}

	@Override
	protected void onCollisionBegin(int otherId) {
		Entity other = mSimController.getEntity(otherId);
		if(!other.hasBehavior(Burning.class)){
				other.createBehavior(new Burning());
		}
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		// TODO Auto-generated method stub

	}

	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub

	}

}
