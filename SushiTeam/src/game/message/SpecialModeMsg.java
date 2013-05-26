package game.message;

import engine.message.BaseMessage;

public class SpecialModeMsg extends BaseMessage{

	public boolean special;

	protected SpecialModeMsg(int destinationEntityID,boolean special) {
		super(destinationEntityID, SushiMessageType.WeaponSpecial);
		this.special = special;
	}

}
