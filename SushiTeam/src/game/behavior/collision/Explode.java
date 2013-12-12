package game.behavior.collision;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

import engine.SimulationController;
import engine.behavior.tools.Collision;
import engine.entity.Entity;
import engine.message.PlaySound;
import game.constants.Sounds;
import game.entity.Bullet;
import game.entity.Projectile;

public class Explode extends Collision{
	protected boolean triggered = false;
	protected int nbBullet = 30;
	protected Array<Projectile> bullets;
	protected float power = 25;
	private Entity src;
	
	public Explode(Entity src){
		this.src = src;
	}
	
	@Override
	protected void onCollisionBegin(int otherId) {
		triggered = true;
	}

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		bullets = new Array<Projectile>();
		createBullets();
	}

	protected void createBullets() {

	}

	@Override
	protected void onCollisionEnd(int otherId) {
	}

	@Override
	public void update(float dTime) {
		if(triggered){
			mEntity.destroy();
			explode();
		}

	}

	protected void explode() {
		float a = MathUtils.PI*2/(nbBullet);
		for(int i = 0;i < nbBullet;i++){
			Bullet bullet = (Bullet) mSimController.createParticle(new Bullet(-1,src), new Vector2());
			bullet.getBody().setActive(false);
			Body b = bullet.getBody();
			Vector2 pos = new Vector2();
			float cos = MathUtils.cos(a*i);
			float sin = MathUtils.sin(a*i);
			pos.x += (1)*cos;
			pos.y += (1)*sin;
			Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
			b.setLinearVelocity(vel);
			b.setTransform(pos, a);
			bullets.add(bullet);
		} 
		for (Projectile bullet : bullets) {
			bullet.getBody().setActive(true);
			Body b = bullet.getBody();
			Body src = mEntity.getBody();
			Vector2 pos = src.getPosition();
			pos.add(b.getPosition());
			b.setTransform(pos, mEntity.getAngle());
			bullet.setTTL(400);
		}
		mSimController.sendMessage(new PlaySound(Sounds.rocketBlast));

	}

}
