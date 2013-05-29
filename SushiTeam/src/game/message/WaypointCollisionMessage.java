package game.message;

import com.badlogic.gdx.math.Vector2;

import engine.message.BaseMessage;

public class WaypointCollisionMessage extends BaseMessage {
	public Vector2 mDir;
	
	public WaypointCollisionMessage(int destinationEntityID, Vector2 dir) {
		super(destinationEntityID, SushiMessageType.WayPoint);
		mDir = dir;
	}
}
