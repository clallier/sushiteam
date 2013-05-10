package game.behavior.weapon;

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

public abstract class BaseGun extends Weapon {

	public BaseGun(){
		super();
		weaponTexture = Textures.GUIgun;
	}
	
	int power = 30;
	int range = 12500;
	@Override
	protected boolean fire() {
		try {
			Bullet bullet = mSimController.createEntity(Bullet.class.getName(), 0, 0);
			Body src = mEntity.getBody();
			Body b = bullet.getBody();
			Vector2 pos = src.getPosition();
			double cos = MathUtils.cos(src.getAngle());
			double sin = MathUtils.sin(src.getAngle());
			pos.x += (mEntity.getSize().x +1)*cos+MathUtils.random.nextDouble()*2*sin;
			pos.y += (mEntity.getSize().y +1)*sin+MathUtils.random.nextDouble()*2*cos;
			b.setTransform(pos, src.getAngle());
			Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
			b.setLinearVelocity(vel);
			Temporary t = bullet.createBehavior(Temporary.class.getName());
			mSimController.sendMessage(new SoundMessage(Sounds.bullet));
			t.setTimer(range/power);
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
