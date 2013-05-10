package game.behavior.weapon;

import game.Models;
import game.Textures;

public class MiniGun extends BaseGun{

	public MiniGun(){
		super();
		range*=1.5;
		weaponTexture = Textures.GUIminigun;
		oriented = Models.minigun;
	}
	
	@Override
	protected float getShotPerSec() {
		return 10;
	}

}
