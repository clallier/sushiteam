package game.behavior.weapon;

import engine.message.SoundMessage;
import game.Ammo;
import game.Ammo.AmmoType;
import game.Sounds;
import game.Textures;
import game.entity.Bullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public abstract class BaseGun extends Weapon {

	protected int power = 30;
	protected int range = 12500;
	protected float maxDeviation = 0.01f; //max
	private float deviation = 0; //current value
	protected float oscil = 0f;

	public BaseGun(){
		super();
		weaponTexture = Textures.GUIgun;
	}



	public Array<Vector2> getFirePosition(){
		Body src = mEntity.getBody();
		Vector2 pos = src.getPosition();
		double cos = MathUtils.cos(src.getAngle());
		double sin = MathUtils.sin(src.getAngle());
		float oscilation = (float) (MathUtils.random.nextDouble()-0.5)*oscil;
		pos.x += (firePoint.getPoint(mEntity.getOrient()).x)+oscilation*sin;
		pos.y += (firePoint.getPoint(mEntity.getOrient()).y)+oscilation*cos;
		Array<Vector2> poss = new Array<Vector2>();
		poss.add(pos);
		return poss;
	}

	@Override
	protected boolean fire() {
		try {
			for (Vector2 p : getFirePosition()) {
				float d = (float) (MathUtils.random.nextDouble()*deviation)-deviation/2;
				createProjectile(p, Bullet.class.getName(), power, range,d);
				mSimController.sendMessage(new SoundMessage(Sounds.bullet));
			}
			incrementDev();
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return true;
	}

	private void incrementDev() {
		if(deviation < maxDeviation)
			deviation += 0.1f;
	}

	@Override
	protected void onToggledOff() {
		super.onToggledOff();
		deviation = 0;
	}

	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Bullet,30, 3);
		return a;
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 1;
	}
}
