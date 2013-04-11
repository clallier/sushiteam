package game.behavior.collision;

public class Dammage extends Collision{

	@Override
	protected void onCollision(int otherId) {
		mSimController.removeEntity(otherId);		
	}

	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub
	}

}
