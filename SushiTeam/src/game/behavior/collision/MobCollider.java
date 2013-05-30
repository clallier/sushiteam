package game.behavior.collision;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import engine.message.BaseMessage;
import game.Constants;
import game.behavior.tags.WallTAG;
import game.entity.Waypoint;
import game.message.MobCollideMessage;
import game.message.SushiMessageType;

public class MobCollider extends Collision {

	Vector2 mDir;
	boolean isColliding = false, isWallColliding=false;
	
	public MobCollider() {
		askSensor = false;
		mDir = new Vector2();
	}
	
	@Override
	protected void onCollisionBegin(int otherId) {
		Entity other = mSimController.getEntity(otherId);

		// walls and other mobs
		if(other.hasBehaviour(EnnemyTAG.class)) {
			isColliding = true;
			
			Vector2 d = other.getBody().getPosition().sub(mEntity.getBody().getPosition()).cpy().nor();
			mDir = d.rotate(-90);
			Vector2 o = d.rotate(90);
			other.sendMessage(new MobCollideMessage(otherId, o));
		} else if (other.hasBehaviour(WallTAG.class)) {
			isWallColliding = true;
		}
	}

	private Vector2 changeDir() {
		mDir = new Vector2(MathUtils.random(-1f,1f), MathUtils.random(-1f,1f));
		mDir.nor();
		return mDir;
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		isColliding = false;
		isWallColliding = false;
	}

	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub

	}
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == SushiMessageType.MobCollide && 
				msg.destEntityID == mEntity.getId()) {
			MobCollideMessage m = (MobCollideMessage)msg; 
			isColliding = true;
			mDir = m.mDir;
			return true;
		}
		return super.sendMessage(msg);
	}
	
	public boolean isColliding() {
		return isColliding;
	}
	
	public boolean isWallColliding() {
		return isWallColliding;
	}
	
	public Vector2 getDir() {
		return mDir;
	}


}
