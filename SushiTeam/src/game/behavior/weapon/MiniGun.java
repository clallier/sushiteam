package game.behavior.weapon;

import engine.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.Constants;
import game.Models;
import game.Textures;

public class MiniGun extends BaseGun{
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
	}

	@Override
	protected Ammo initAmmo() {
		return new Ammo(AmmoType.Bullet, 120, 2);
	}

	@Override
	public float getShotPerSec() {
		return 10;
	}

}
