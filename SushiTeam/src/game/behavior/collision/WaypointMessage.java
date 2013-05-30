package game.behavior.collision;

import com.badlogic.gdx.math.Vector2;

import engine.message.BaseMessage;
import game.message.SushiMessageType;

public class WaypointMessage extends BaseMessage {

	public Vector2 mDir = new Vector2();
	
	protected WaypointMessage(int destinationEntityID, Vector2 dir) {
		super(destinationEntityID, SushiMessageType.Waypoint);
		mDir = dir;
	}

}
