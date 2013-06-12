package game.message;

import engine.message.BaseMessage;

public class DammageMessage extends BaseMessage {
	public float mDamage;
	public int src;

	public DammageMessage(int destinationEntityID, float damage,int idsrc) {
		super(destinationEntityID, SushiMessageType.Damage);
		mDamage = damage;
		src = idsrc;
	}

}
