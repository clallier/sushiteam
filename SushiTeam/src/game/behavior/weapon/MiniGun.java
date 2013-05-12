package game.behavior.weapon;

import game.Ammo;
import game.Models;
import game.Textures;
import game.Ammo.AmmoType;

public class MiniGun extends BaseGun{

	public MiniGun(){
		super();
		range*=1.5;
		oscil=2.3f;
		maxDeviation = 1f;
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
		return 10;
	}

}
