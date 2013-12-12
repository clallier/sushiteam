package game.behavior.weapon;

import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Textures;

public class MiniGun extends BaseGun{
	private float baseRange;
	private float basePower;

	@Override
	protected HotPoint initFirePoint() {
		weaponW = 2.1f;
		weaponH = 0.5f;
		return super.initFirePoint();
	}
	
	public MiniGun(){
		super();
		range*=1.5;
		oscil=0.4f;
		maxDeviation = 1.5f;
		power*=2;
		weaponTexture = Textures.GUIminigun;
		oriented = Models.minigun;
		if(Constants.hard){
			range = Constants.HMinigunRange*Constants.rangeScale;
			power = Constants.HMinigunPower*Constants.powerScale;
		}
		baseRange = range;
		basePower = power;
	}

	@Override
	protected Ammo initAmmo() {
		return new Ammo(AmmoType.Bullet, Constants.minigunAmmo, 2);
	}

	@Override
	public float getShotPerSec() {
		return 15;
	}

	@Override
	public void specialOn() {
		super.specialOn();
		range = baseRange*4;
		power = basePower*2;
		setShotPerSec(getShotPerSec()*10);
	}

	@Override
	public void specialOff() {
		super.specialOff();
		range = baseRange;
		power = basePower;
		setShotPerSec(getShotPerSec());
	}

}
