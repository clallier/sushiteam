package game.behavior.weapon;

import engine.render.HotPoint;
import game.Constants;

public class Gun extends BaseGun {

	public Gun(){
		if(Constants.hard){
			range = Constants.HGunRange*Constants.rangeScale;
			power = Constants.HGunPower*Constants.powerScale;
		}
	}
	
	@Override
	protected HotPoint initFirePoint() {
		 weaponW = 1.0f;
		 weaponH = 0.5f;
		return super.initFirePoint();
	}
	
	@Override
	public float getShotPerSec() {
		return 2;
	}

}
