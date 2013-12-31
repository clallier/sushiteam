package game.behavior.weapon;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.message.PlaySound;
import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Sounds;
import game.constants.Textures;
import game.entity.MinigunBullet;

public class MiniGun extends BaseGun{
	private float baseRange;
	private float basePower;
	
	@Override
	protected HotPoint initFirePoint() {
		weaponW = 2.1f;
		weaponH = -0.6f;
		return super.initFirePoint();
	}
	
	public MiniGun(){
		super();
		range *= 1.5;
		maxDeviation = 0.00f;
		maxOscil = .5f;
		recoil = 2000;
		oscilationSpeed = .004f;
		power*=2;
		weaponTexture = Textures.GUIminigun;
		oriented = Models.minigun;
		if(Constants.hard){
			range = Constants.HMinigunRange*Constants.rangeScale;
			power = Constants.HMinigunPower*Constants.powerScale;
		}
		baseRange = range;
		basePower = power;
	}
	
	@Override
	protected boolean fire() {
		fireLight.setActive(true);
		fireTiming = 0;
		for (Vector2 p : getFirePosition()) {
			float d = (float) (MathUtils.random.nextDouble()*deviation)-deviation/2;
			createProjectile(p, new MinigunBullet(-1,mEntity), power, range,d);
			mSimController.sendMessage(new PlaySound(Sounds.bullet));
		}
		incrementDev();
		return true;
	}
	
	@Override
	public void onUpdateWhileToggled(float dt) {
		super.onUpdateWhileToggled(dt);
	}

	@Override
	protected Ammo initAmmo() {
		return new Ammo(AmmoType.Bullet, Constants.minigunAmmo, 2);
	}

	@Override
	public float getShotPerSec() {
		return 20;
	}

	@Override
	public void specialOn() {
		super.specialOn();
		range = baseRange*4;
		power = basePower*2;
		setShotPerSec(getShotPerSec()*10);
	}

	@Override
	public void specialOff() {
		super.specialOff();
		range = baseRange;
		power = basePower;
		setShotPerSec(getShotPerSec());
	}

}
