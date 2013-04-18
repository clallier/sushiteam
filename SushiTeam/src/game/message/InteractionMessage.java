package game.message;

import engine.message.BaseMessage;

public class InteractionMessage extends BaseMessage{

	public int from;

	public InteractionMessage(int from,int to) {
		super(to,SushiMessageType.Interact);
		this.from = from;
	}

}
