package game.behavior.weapon;

import engine.behavior.Box2DRenderer;
import game.Ammo;
import game.Ammo.AmmoType;
import game.entity.Rocket;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

public class RocketLauncher extends Weapon{
	float power = 10;
	
	@Override
	protected float getShotPerSec() {
		return 1;
	}

	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Rocket, 1, 3);
		a.addCharger(1);
		return a;
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 1;
	}

	@Override
	protected boolean fire() {
		consumeAmmo(1);
		try {
			Rocket bullet = mSimController.createEntity(Rocket.class.getName(), 0, 0);
			bullet.setRenderer(Box2DRenderer.class.getName());
			Body src = mEntity.getBody();
			Body b = bullet.getBody();
			Vector2 pos = src.getPosition();
			//TODO Fire position?
			double cos = MathUtils.cos(src.getAngle());
			double sin = MathUtils.sin(src.getAngle());
			pos.x += (2.5)*cos;
			pos.y += (2.5)*sin;
			b.setTransform(pos, src.getAngle());
			Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
			b.setLinearVelocity(vel);
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return true;
	}

}
