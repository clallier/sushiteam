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
		float width = mEntity.getSize().x;
		float height = mEntity.getSize().y;
		float weaponW = 4.3f;
		float weaponH = 0.4f;
		Vector2 e = new Vector2(width+weaponW,height+weaponH);
		Vector2 w = new Vector2(0,0);
		Vector2 n = new Vector2(0,0);
		Vector2 s = new Vector2(0,0);
		return new HotPoint(n,s,e,w);
	}


}
