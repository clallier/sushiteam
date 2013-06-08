package game.behavior.collision;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.tools.Collision;
import engine.entity.Entity;

public class WaypointCollision extends Collision{

	Vector2 mDir = new Vector2();
	boolean isColliding = false;
	
	@Override
	protected void onCollisionBegin(int otherId) {
		Entity other = mSimController.getEntity(otherId);
		
		if (other.hasBehaviour(EnnemyTAG.class)){
			other.sendMessage(new WaypointMessage(otherId, mDir));			
		}
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		isColliding = false;
	}

	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub
	}

	public void setDir(Vector2 dir) {
		mDir = dir;
	}

}
