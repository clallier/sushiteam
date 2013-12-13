package game.behavior.weapon;

import engine.message.PlaySound;
import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Sounds;
import game.constants.Textures;
import game.entity.Beam;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public class DualGun extends BaseGun{
	float baseRange = range;
	public DualGun(){
		super();
		range*=1.5;
		maxDeviation = 0.0f;
		weaponTexture = Textures.GUIdualgun;
		oriented = Models.dualgun;
		if(Constants.hard){
			range = Constants.HDGunRange*Constants.rangeScale;
			power = Constants.HDGunPower*Constants.powerScale;
		}
		baseRange = range;
		basePower = power;
	}

	@Override
	protected HotPoint initFirePoint() {
		weaponW = 1.5f;
		weaponH = 1f;
		return super.initFirePoint();
	}

	float gun = 1;
	float doubleShotRate = 0.2f;
	float space = 0.15f;
	private float basePower;

	@Override
	public Array<Vector2> getFirePosition() {
		Array<Vector2> poss = new Array<Vector2>();
		Vector2 pos = getGunPos();
		poss.add(pos);
		gun*=-1;
		if(MathUtils.random.nextDouble() > 1-doubleShotRate){
			poss.add(getGunPos());
			gun*=-1;
		}
		return poss;
	}

	@Override
	protected boolean fire() {
		if(!special){
			return super.fire();
		}
		else{
			for (Vector2 p : getFirePosition()) {
				float d = (float) (MathUtils.random.nextDouble()*deviation)-deviation/2;
				createProjectile(p, new Beam(-1,4,mEntity), power, range,d);
				mSimController.sendMessage(new PlaySound(Sounds.shortLaser));
			}
			incrementDev();
			return true;
		}
	}

	private Vector2 getGunPos() {
		Body src = mEntity.getBody();
		Vector2 pos = src.getPosition().cpy();
		double cos = MathUtils.cos(mEntity.getAngle());
		double sin = MathUtils.sin(mEntity.getAngle());
		float oscilation = (float) (MathUtils.random.nextDouble()*oscil);
		pos.x += firePoint.getPoint(mEntity.getOrient()).x;
		pos.y += firePoint.getPoint(mEntity.getOrient()).y;

		pos.x += (oscilation+space*gun)*sin;
		pos.y += (oscilation+space*gun)*cos;
		return pos;
	}
	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Bullet,Constants.dualgunAmmo, 3);
		return a;
	}

	@Override
	public float getShotPerSec() {
		return 4;
	}

	@Override
	public void specialOn() {
		super.specialOn();
		range = baseRange*4;
		power = basePower*2;
		setShotPerSec(getShotPerSec()*2);
		doubleShotRate = 0.5f;
	}

	@Override
	public void specialOff() {
		super.specialOff();
		doubleShotRate = 0.2f;
		range=baseRange;
		power = basePower;
		setShotPerSec(getShotPerSec());
	}



}
