package game.behavior.collision;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import game.message.SushiMessageType;

public class WaypointListener extends Behavior {
	
	Vector2 mDir = new Vector2();
	boolean isColliding = false;
	
	public boolean isColliding() {
		return isColliding;
	}
	
	public void setColliding(boolean b) {
		isColliding = b;
	}
	
	public Vector2 getDir() {
		return mDir;
	}

	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub
	}
	
	@Override
	public boolean handleMessage(BaseMessage msg) {
		
		if(msg.messageType == SushiMessageType.Waypoint) {
			WaypointMessage m = (WaypointMessage)msg;
			this.mDir = m.mDir;
			isColliding = true;
			return true;
		}
		
		return super.handleMessage(msg);
	}

}
