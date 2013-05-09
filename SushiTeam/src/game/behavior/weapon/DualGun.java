package game.behavior.weapon;

import game.Models;
import game.Textures;

public class DualGun extends BaseGun{

	public DualGun(){
		super();
		weaponTexture = Textures.GUIdualgun;
		oriented = Models.dualgun;
	}
	
	@Override
	protected float getShotPerSec() {
		return 4;
	}

}
