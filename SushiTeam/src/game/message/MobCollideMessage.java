package game.message;

import com.badlogic.gdx.math.Vector2;

import engine.message.BaseMessage;

public class MobCollideMessage extends BaseMessage {
	public Vector2 mDir = new Vector2(); 

	public MobCollideMessage(int destinationEntityID, Vector2 dir) {
		super(destinationEntityID, SushiMessageType.MobCollide);
		this.mDir = dir;
	}

}
