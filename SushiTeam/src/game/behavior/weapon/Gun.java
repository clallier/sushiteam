package game.behavior.weapon;

import engine.HotPoint;
import game.Constants;

public class Gun extends BaseGun {

	public Gun(){
		if(Constants.hard){
			range = Constants.HGunRange;
			power = Constants.HGunPower;
		}
	}
	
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
