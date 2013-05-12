package game.behavior.weapon;

import game.Models;
import game.Textures;


public class SMG extends BaseGun {

	public SMG(){
		super();
		weaponTexture = Textures.GUIsmg;
		oriented = Models.smg;
		oscil = 1;
		maxDeviation = 0.3f;
	}
	
	@Override
	protected float getShotPerSec() {
		return 5;
	}	


}
