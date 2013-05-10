package game.behavior.weapon;

import engine.Entity;
import engine.message.SoundMessage;
import game.Ammo;
import game.Ammo.AmmoType;
import game.Sounds;
import game.Textures;
import game.behavior.Temporary;
import game.entity.Bullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public abstract class BaseGun extends Weapon {

	protected int power = 30;
	protected int range = 12500;
	protected float dev = 0.3f;
	protected float oscil = 0.1f;

	public BaseGun(){
		super();
		weaponTexture = Textures.GUIgun;
	}

	public Entity createProjectile(Vector2 pos,String type,int power,int range,float deviation) throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		Entity bullet = mSimController.createEntity(type, 0, 0);
		Body b = bullet.getBody();
		b.setTransform(pos, mEntity.getBody().getAngle());
		float cos = MathUtils.cos(mEntity.getBody().getAngle()+deviation);
		float sin = MathUtils.sin(mEntity.getBody().getAngle()+deviation);
		Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
		b.setLinearVelocity(vel);
		Temporary t = bullet.createBehavior(Temporary.class.getName());
		mSimController.sendMessage(new SoundMessage(Sounds.bullet));
		t.setTimer(range/power);
		return bullet;
	}

	public Array<Vector2> getFirePosition(){
		Body src = mEntity.getBody();
		Vector2 pos = src.getPosition();
		double cos = MathUtils.cos(src.getAngle());
		double sin = MathUtils.sin(src.getAngle());
		float oscilation = (float) (MathUtils.random.nextDouble()*oscil);
		pos.x += (mEntity.getSize().x +1)*cos+oscilation*sin;
		pos.y += (mEntity.getSize().y +1)*sin+oscilation*cos;
		Array<Vector2> poss = new Array<Vector2>();
		poss.add(pos);
		return poss;
	}

	@Override
	protected boolean fire() {
		try {
			for (Vector2 p : getFirePosition()) {
				float deviation = (float) (MathUtils.random.nextDouble()*dev)-dev/2;
				createProjectile(p, Bullet.class.getName(), power, range,deviation);
			}
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return true;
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
