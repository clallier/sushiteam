package game.message;

import engine.message.BaseMessage;

public class LockRotMessage extends BaseMessage{

	public boolean lock;
	public LockRotMessage(int id, boolean lock) {
		super(id,SushiMessageType.LockRotation);
		this.lock = lock;
	}

}
