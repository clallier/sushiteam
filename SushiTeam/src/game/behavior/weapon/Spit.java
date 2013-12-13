package game.behavior.weapon;

import engine.message.PlaySound;
import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Sounds;
import game.entity.AcidSpit;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

public class Spit extends Weapon{

	float power = 15;
	float range = 10000;
	
	@Override
	public float getShotPerSec() {
		return 0.1f;
	}

	@Override
	protected Ammo initAmmo() {
		setUseAmmo(false);
		return new Ammo(AmmoType.Bullet,0,0);
	}
	
	@Override
	protected HotPoint initFirePoint() {
		weaponW = 1;
		return super.initFirePoint();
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
		createEntityProj(pos, new AcidSpit(), power, range, 0,mEntity.getAngle()+MathUtils.PI);
		mSimController.sendMessage(new PlaySound(Sounds.spit));
		return true;
	}

}
