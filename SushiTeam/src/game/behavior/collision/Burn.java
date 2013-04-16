package game.behavior.collision;

import engine.Entity;
import engine.SimulationController;

public class Burn extends Collision {

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
	}
	
	@Override
	protected void onCollisionBegin(int otherId) {
		Entity other = mSimController.getEntity(otherId);
		if(!other.hasBehavior(Burning.class.getName())){
			try {
				other.createBehavior(Burning.class.getName());
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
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
