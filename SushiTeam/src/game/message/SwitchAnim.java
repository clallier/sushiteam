package game.message;

import engine.message.BaseMessage;

public class SwitchAnim extends BaseMessage{

	public String state;

	public SwitchAnim(int destinationEntityID, String state) {
		super(destinationEntityID, SushiMessageType.switchAnim);
		this.state = state;
	}

}
