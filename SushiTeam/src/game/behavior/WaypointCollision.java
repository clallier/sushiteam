package game.behavior;

import engine.Entity;
import game.behavior.collision.Collision;
import game.behavior.collision.EnnemyTAG;
import game.message.WaypointCollisionMessage;

import com.badlogic.gdx.math.Vector2;

public class WaypointCollision extends Collision {

	Vector2 mDir = new Vector2();
	
	@Override
	protected void onCollisionBegin(int otherId) {
		Entity other = mSimController.getEntity(otherId);
		if(other.hasBehaviour(EnnemyTAG.class)) {
			other.sendMessage(new WaypointCollisionMessage(otherId, mDir));
		}
	}

	@Override
	protected void onCollisionEnd(int otherId) {
	}

	@Override
	public void update(float dTime) {
	}
	
	public Vector2 getDir() {
		return mDir;
	}

	public void setDir(Vector2 mDir) {
		this.mDir = mDir;
	}

}
