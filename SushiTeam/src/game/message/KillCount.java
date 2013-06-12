package game.message;

import engine.message.BaseMessage;

public class KillCount extends BaseMessage{

	public int count;

	public KillCount(int id,int k) {
		super(id,SushiMessageType.killCount);
		this.count = k;
	}

}
