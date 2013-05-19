package game.behavior.weapon;

import engine.HotPoint;
import game.Constants;

public class Gun extends BaseGun {

	@Override
	protected HotPoint initFirePoint() {
		 width = mEntity.getSize().x/2;
		 height = 0;
		 weaponW = 1.0f*Constants.baseScale.x;
		 weaponH = 0.25f*Constants.baseScale.y;
		return super.initFirePoint();
	}
	
	@Override
	protected float getShotPerSec() {
		return 2;
	}

}
