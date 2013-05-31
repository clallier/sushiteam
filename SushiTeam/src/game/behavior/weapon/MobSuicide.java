package game.behavior.weapon;

import engine.Entity;
import engine.SimulationController;
import game.Ammo;
import game.Ammo.AmmoType;
import game.entity.Bullet;
import game.entity.Flame;
import game.entity.Particle;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public class MobSuicide extends Weapon{
	private float nbBullet = 10;
	private float power = 10;
	private Array<Particle> bullets;

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		createBullets();
	}
	
	@Override
	public float getShotPerSec() {
		return 1;
	}
	protected void createBullets() {
		float a = MathUtils.PI*2/(nbBullet );
		for(int i = 0;i < nbBullet;i++){
			Bullet bullet = (Bullet) mSimController.createParticle(new Flame(-1), new Vector2());
			bullet.getBody().setActive(false);
			Body b = bullet.getBody();
			Vector2 pos = new Vector2();
			float cos = MathUtils.cos(a*i);
			float sin = MathUtils.sin(a*i);
			pos.x += (1)*cos;
			pos.y += (1)*sin;
			Vector2 vel = new Vector2((float)(power *cos),(float)(power*sin));
			b.setLinearVelocity(vel);
			b.setTransform(pos, a);
			bullets.add(bullet);
		} 
	}
	@Override
	protected Ammo initAmmo() {
		return new Ammo(AmmoType.Bullet,0,0);
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 0;
	}

	@Override
	protected boolean fire() {
		mEntity.destroy();
		for (Particle bullet : bullets) {
			bullet.getBody().setActive(true);
			Body b = bullet.getBody();
			Body src = mEntity.getBody();
			Vector2 pos = src.getPosition();
			pos.add(b.getPosition());
			b.setTransform(pos, mEntity.getAngle());
			bullet.setTTL(200);
		}
		return true;
	}
	
	@Override
	public void dispose() {
		super.dispose();
		fire();
	}

}
