package game.behavior.collision;

import engine.Entity;
import engine.SimulationController;
import engine.behavior.Box2DRenderer;
import engine.message.SoundMessage;
import game.Sounds;
import game.behavior.Temporary;
import game.entity.Bullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;


public class Explode extends Collision{
	boolean triggered = false;
	int nbBullet = 50;
	Array<Bullet> bullets;
	float power = 50;
	@Override
	protected void onCollisionBegin(int otherId) {
		triggered = true;

	}

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		bullets = new Array<Bullet>();
		createBullets();
	}

	private void createBullets() {
		try {
			float a = MathUtils.PI*2/(nbBullet);
			for(int i = 0;i < nbBullet;i++){
				Bullet bullet = mSimController.createEntity(Bullet.class.getName(), 0, 0);
				bullet.setRenderer(Box2DRenderer.class.getName());
				bullet.getBody().setActive(false);
				Body b = bullet.getBody();
				Vector2 pos = new Vector2();
				float cos = MathUtils.cos(a*i);
				float sin = MathUtils.sin(a*i);
				pos.x += (0.1)*cos;
				pos.y += (0.1)*sin;
				Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
				b.setLinearVelocity(vel);
				b.setTransform(pos, a);
				bullets.add(bullet);
			} 
		}		
		catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		// TODO Auto-generated method stub

	}

	@Override
	public void update(float dTime) {
		if(triggered){
			mSimController.removeEntity(mEntity.getId());
			explode();
		}

	}

	protected void explode() {
		for (Bullet bullet : bullets) {
 			bullet.getBody().setActive(true);
			Body b = bullet.getBody();
			Body src = mEntity.getBody();
			Vector2 pos = src.getPosition();
			pos.add(b.getPosition());
			b.setTransform(pos, src.getAngle());
			Temporary t = null;
			try {
				t = bullet.createBehavior(Temporary.class.getName());
				t.setTimer(400);
				
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
		}
		mSimController.sendMessage(new SoundMessage(Sounds.rocketBlast));

	}

}
