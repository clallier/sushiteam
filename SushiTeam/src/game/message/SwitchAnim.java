package game.message;

import engine.message.BaseMessage;

public class SwitchAnim extends BaseMessage{

	public String state;
	public int count;

	public SwitchAnim(int destinationEntityID, String state,int count) {
		super(destinationEntityID, SushiMessageType.switchAnim);
		this.count = count;
		this.state = state;
	}

}
