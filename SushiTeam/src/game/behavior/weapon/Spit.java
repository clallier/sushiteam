package game.behavior.weapon;

import game.Ammo;
import game.Ammo.AmmoType;
import game.entity.AcidSpit;

import com.badlogic.gdx.math.Vector2;

public class Spit extends Weapon{

	float power = 10;
	float range = 10000;
	
	@Override
	public float getShotPerSec() {
		return 0.33f;
	}

	@Override
	protected Ammo initAmmo() {
		setUseAmmo(false);
		return new Ammo(AmmoType.Bullet,0,0);
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 0;
	}

	@Override
	protected boolean fire() {
		Vector2 pos = new Vector2(mEntity.getBody().getPosition());
		pos.x += (firePoint.getPoint(mEntity.getOrient()).x);
		pos.y += (firePoint.getPoint(mEntity.getOrient()).y);
		createEntityProj(pos, new AcidSpit(), power, range, 0);
		return true;
	}

}
