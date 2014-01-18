package game.message;

import engine.message.BaseMessage;

public class StartOfLevel extends BaseMessage {

	public StartOfLevel() {
		super(SushiMessageType.StartOfLevel);
	}

}
