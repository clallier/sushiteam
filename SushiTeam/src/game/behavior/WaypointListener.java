package game.behavior;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import game.message.SushiMessageType;
import game.message.WaypointCollisionMessage;

public class WaypointListener extends Behavior {
	
	Vector2 mDir = null;
	
	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub
	}
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == SushiMessageType.WayPoint) {
			WaypointCollisionMessage m = (WaypointCollisionMessage)msg; 
			mDir = m.mDir;
			return true;
		}
		return super.sendMessage(msg);
	}

	public Vector2 getDir() {
		return mDir;
	}
}
