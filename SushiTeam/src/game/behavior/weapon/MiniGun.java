package game.behavior.weapon;

import engine.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.Constants;
import game.Models;
import game.Textures;

public class MiniGun extends BaseGun{
	private float baseRange;
	private float basePower;

	@Override
	protected HotPoint initFirePoint() {
		width = mEntity.getSize().x/2;
		height = 0;
		weaponW = 2.1f;
		weaponH = -0.35f;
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
			range = Constants.HMinigunRange;
			power = Constants.HMinigunPower;
		}
		baseRange = range;
		basePower = power;
	}

	@Override
	protected Ammo initAmmo() {
		return new Ammo(AmmoType.Bullet, 120, 2);
	}

	@Override
	public float getShotPerSec() {
		return 10;
	}

	@Override
	public void specialOn() {
		super.specialOn();
		range = baseRange*4;
		power = basePower*2;
		setShotPerSec(getShotPerSec()*1000);
	}

	@Override
	public void specialOff() {
		super.specialOff();
		range = baseRange;
		power = basePower;
		setShotPerSec(getShotPerSec());
	}

}
