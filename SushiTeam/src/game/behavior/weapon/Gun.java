package game.behavior.weapon;

import com.badlogic.gdx.math.Vector2;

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
		float width = mEntity.getSize().x;
		float height = mEntity.getSize().y;
		float weaponW = 2.3f;
		float weaponH = 0.5f;
		Vector2 e = new Vector2(width+weaponW,height+weaponH);
		Vector2 w = new Vector2(0,0);
		Vector2 n = new Vector2(0,0);
		Vector2 s = new Vector2(0,0);
		return new HotPoint(n,s,e,w);
	}
	
	@Override
	protected float getShotPerSec() {
		return 2;
	}

}
