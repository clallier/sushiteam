package game.message;

import engine.message.BaseMessage;

public class EndOfLevel extends BaseMessage {

	public EndOfLevel() {
		super(SushiMessageType.EndOfLevel);
	}

}
