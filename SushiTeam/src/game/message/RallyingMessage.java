package game.message;

import engine.message.BaseMessage;

public class RallyingMessage extends BaseMessage{

	public int rallyPoint;

	public RallyingMessage(int rally) {
		super(SushiMessageType.RallyPoint);
		this.rallyPoint = rally;
	}

	
}
