package game.behavior.weapon;

import engine.HotPoint;

public class Gun extends BaseGun {

//	@Override
//	public boolean sendMessage(BaseMessage msg) {
//		if(msg.messageType == MessageType.Input){
//			InputMessage m = (InputMessage) msg;
//			if(mEntity instanceof Hero){
//				Hero h = (Hero)mEntity;
//				if(m.mAAction && (isPrimary() || h.getPrimary() == null || (h.getPrimary().getAmmo().isEmpty())&& h.getPrimary().isUp())){
//					FireToggled(m.mAAction);
//				}else{
//					FireToggled(false);
//				}
//			}
//			return true;
//		}
//		return false;
//
//	}

	@Override
	protected HotPoint initFirePoint() {
		 width = mEntity.getSize().x;
		 height = mEntity.getSize().y;
		 weaponW = 2.3f;
		 weaponH = 0.5f;
		return super.initFirePoint();
	}
	
	@Override
	protected float getShotPerSec() {
		return 2;
	}

}
