package game.behavior.weapon;

import com.badlogic.gdx.math.Vector2;

import engine.HotPoint;
import game.Ammo;
import game.Models;
import game.Textures;
import game.Ammo.AmmoType;

public class MiniGun extends BaseGun{
	@Override
	protected HotPoint initFirePoint() {
		float width = mEntity.getSize().x;
		float height = mEntity.getSize().y;
		float weaponW = 5f;
		float weaponH = -0.6f;
		Vector2 e = new Vector2(width+weaponW,height+weaponH);
		Vector2 w = new Vector2(0,0);
		Vector2 n = new Vector2(0,0);
		Vector2 s = new Vector2(0,0);
		return new HotPoint(n,s,e,w);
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
		return 10;
	}

}
