package game.behavior.weapon;

import engine.Entity;
import engine.SimulationController;
import engine.message.SoundMessage;
import game.Sounds;
import game.behavior.collision.Collision;
import game.behavior.tags.AllyTag;
import game.entity.Bullet;
import game.entity.Particle;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public class MobSuicide extends Collision{
	private float nbBullet = 10;
	private float power = 15;
	private Array<Particle> bullets = new Array<Particle>();
	private int blinkTime;
	private boolean triggered;
	private boolean exploded;

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		askSensor = false;
		createBullets();
	}


	protected void createBullets() {
		float a = MathUtils.PI*2/(nbBullet );
		for(int i = 0;i < nbBullet;i++){
			Bullet bullet = (Bullet) mSimController.createParticle(new Bullet(-1,mEntity), new Vector2());
			bullet.d.friendlyFire=true;
			bullet.getBody().setActive(false);
			Body b = bullet.getBody();
			Vector2 pos = new Vector2();
			float cos = MathUtils.cos(a*i);
			float sin = MathUtils.sin(a*i);
			pos.x += (2)*cos;
			pos.y += (2)*sin;
			Vector2 vel = new Vector2((float)(power *cos),(float)(power*sin));
			b.setLinearVelocity(vel);
			b.setTransform(pos, a);
			bullets.add(bullet);
		} 
	}

	@Override
	public void update(float dTime) {
		if(triggered){
			explode();
			triggered = false;
		}
		blinkTime -= dTime;
		if(blinkTime <= 250)
			mEntity.getRenderer().setColor(Color.RED);
		else
			mEntity.getRenderer().setColor(Color.WHITE);
		if(blinkTime < 0)
			blinkTime = 500;
	}

	@Override
	public void dispose() {
		explode();
		super.dispose();
	}

	private void explode() {
		if(!exploded){
			mSimController.sendMessage(new SoundMessage(Sounds.splatch));
			exploded = true;
			mEntity.getBody().setActive(false);
			for (Particle bullet : bullets) {
				Body b = bullet.getBody();
				Body src = mEntity.getBody();
				Vector2 pos = b.getPosition();
				pos.add(src.getPosition());
				b.setTransform(pos, mEntity.getAngle());
				bullet.setTTL(400);
				bullet.getBody().setActive(true);

			}
			mEntity.destroy();
		}
	}


	@Override
	protected void onCollisionBegin(int otherId) {
		Entity e = mSimController.getEntity(otherId);
		if(e != null && e.hasBehaviour(AllyTag.class))
			triggered = true;
	}

	@Override
	protected void onCollisionEnd(int otherId) {

	}

}
