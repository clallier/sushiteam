package game.behavior.weapon;

import engine.HotPoint;
import game.Constants;
import game.Models;
import game.Textures;


public class SMG extends BaseGun {

	public SMG(){
		super();
		weaponTexture = Textures.GUIsmg;
		oriented = Models.smg;
		range*=1.2f;
		oscil = 0.3f;
		maxDeviation = 0.3f;
	}
	
	@Override
	protected float getShotPerSec() {
		return 5;
	}	
	
	@Override
	protected HotPoint initFirePoint() {
		 width = mEntity.getSize().x/2;
		 height = 0;
		 weaponW = 1.6f*Constants.baseScale.x;
		 weaponH = 0.2f*Constants.baseScale.y;
		return super.initFirePoint();
	}

}
