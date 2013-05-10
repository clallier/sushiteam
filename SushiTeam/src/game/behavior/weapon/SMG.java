package game.behavior.weapon;

import game.Textures;


public class SMG extends BaseGun {

	public SMG(){
		super();
		weaponTexture = Textures.GUIsmg;
	}
	
	@Override
	protected float getShotPerSec() {
		return 5;
	}	


}
