package game.behavior.weapon;

import engine.HotPoint;
import game.Constants;
import game.Models;
import game.Textures;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public class DualGun extends BaseGun{
	float baseRange = range;
	public DualGun(){
		super();
		range*=1.5;
		maxDeviation = 0.1f;
		weaponTexture = Textures.GUIdualgun;
		oriented = Models.dualgun;
		if(Constants.hard){
			range = Constants.HDGunRange;
			power = Constants.HDGunPower;
		}
		baseRange = range;
	}

	@Override
	protected HotPoint initFirePoint() {
		width = mEntity.getSize().x/2;
		height = 0;
		weaponW = 1f;
		weaponH = 0.2f;
		return super.initFirePoint();
	}

	float gun = 1;
	float doubleShotRate = 0.2f;
	float space = 0.15f;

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

	private Vector2 getGunPos() {
		Body src = mEntity.getBody();
		Vector2 pos = src.getPosition().cpy();
		double cos = MathUtils.cos(src.getAngle());
		double sin = MathUtils.sin(src.getAngle());
		float oscilation = (float) (MathUtils.random.nextDouble()*oscil);
		pos.x += firePoint.getPoint(mEntity.getOrient()).x;
		pos.y += firePoint.getPoint(mEntity.getOrient()).y;

		pos.x += (oscilation+space*gun)*sin;
		pos.y += (oscilation+space*gun)*cos;
		return pos;
	}


	@Override
	public float getShotPerSec() {
		return 4;
	}

	@Override
	public void specialOn() {
		super.specialOn();
		range = baseRange*2;
		setShotPerSec(getShotPerSec()*2);
	}

	@Override
	public void specialOff() {
		super.specialOff();
		range=baseRange;
		setShotPerSec(getShotPerSec());
	}



}
