package game.behavior.weapon;

import engine.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.Models;
import game.Textures;

public class MiniGun extends BaseGun{
	@Override
	protected HotPoint initFirePoint() {
		width = mEntity.getSize().x;
		height = mEntity.getSize().y;
		weaponW = 5f;
		weaponH = -0.6f;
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
	}

	@Override
	protected Ammo initAmmo() {
		return new Ammo(AmmoType.Bullet, 120, 2);
	}

	@Override
	protected float getShotPerSec() {
		return 5000;
	}

}
