package game.behavior.weapon;

import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Constants;

public class Gun extends BaseGun {

	public float basepower;
	private float baserange;
	
	public Gun(){
		if(Constants.hard){
			range = Constants.HGunRange*Constants.rangeScale;
			power = Constants.HGunPower*Constants.powerScale;
			baserange = range;
			basepower = power;
		}
	}
	
	@Override
	protected HotPoint initFirePoint() {
		 weaponW = 0.7f;
		 weaponH = 0.5f;
		return super.initFirePoint();
	}
	
	@Override
	public float getShotPerSec() {
		return 2.5f;
	}
	
	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Bullet,Constants.dualgunAmmo, 3);
		setUseAmmo(false);
		return a;
	}

	@Override
	public void specialOn() {
		super.specialOn();
		range = baserange*2;
		setShotPerSec(getShotPerSec()*4);
	}
	
	@Override
	public void specialOff() {
		super.specialOff();
		range = baserange;
		setShotPerSec(getShotPerSec());
	}
	
}
