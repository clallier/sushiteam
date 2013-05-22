package game.behavior.weapon;

import engine.HotPoint;

public class Gun extends BaseGun {

	@Override
	protected HotPoint initFirePoint() {
		 width = mEntity.getSize().x/2;
		 height = 0;
		 weaponW = 1.0f;
		 weaponH = 0.25f;
		return super.initFirePoint();
	}
	
	@Override
	public float getShotPerSec() {
		return 2;
	}

}
