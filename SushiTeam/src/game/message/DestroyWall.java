package game.message;

import com.badlogic.gdx.math.Rectangle;

import engine.message.BaseMessage;

public class DestroyWall extends BaseMessage {

	public Rectangle area;

	public DestroyWall(Rectangle area) {
		super(SushiMessageType.DestroyWall);
		this.area = area;
	}

}
