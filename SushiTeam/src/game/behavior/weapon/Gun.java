package game.behavior.weapon;

import engine.message.BaseMessage;
import engine.message.InputMessage;
import engine.message.MessageType;
import game.entity.Hero;

public class Gun extends BaseGun {

	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == MessageType.Input){
			InputMessage m = (InputMessage) msg;
			if(mEntity instanceof Hero){
				Hero h = (Hero)mEntity;
				if(m.mAAction && (isPrimary() || h.getPrimary() == null || (h.getPrimary().getAmmo().isEmpty())&& h.getPrimary().isReloaded())){
					FireToggled(m.mAAction);
				}else{
					FireToggled(false);
				}
			}
			return true;
		}
		return false;

	}

	@Override
	protected float getShotPerSec() {
		return 2;
	}

}
