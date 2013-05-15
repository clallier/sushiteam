package game.behavior.weapon;

import com.badlogic.gdx.math.Vector2;

import engine.HotPoint;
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
		 width = mEntity.getSize().x;
		 height = mEntity.getSize().y;
		 weaponW = 4.3f;
		 weaponH = 0.4f;
		return super.initFirePoint();
	}

}
