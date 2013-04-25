package game.message;

import engine.message.BaseMessage;

public class DammageMessage extends BaseMessage {
	public float mDamage;
	
	public DammageMessage(int destinationEntityID, float damage) {
		super(destinationEntityID, SushiMessageType.Damage);
		mDamage = damage;
	}

}
