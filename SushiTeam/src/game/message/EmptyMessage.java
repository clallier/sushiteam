package game.message;

import engine.message.BaseMessage;
import engine.message.IMessageType;

public class EmptyMessage extends BaseMessage {

	public EmptyMessage(int destinationEntityID, IMessageType messageType) {
		super(destinationEntityID, messageType);
	}


}
