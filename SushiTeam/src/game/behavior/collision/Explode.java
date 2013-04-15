package game.behavior.collision;

import engine.behavior.Box2DRenderer;
import game.behavior.Temporary;
import game.entity.Bullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;


public class Explode extends Collision{
	boolean triggered = false;

	int nbBullet = 100;
	float power = 30;
	@Override
	protected void onCollisionBegin(int otherId) {
		triggered = true;
		
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(float dTime) {
		if(triggered)
			explode();
		
	}

	private void explode() {
		mSimController.removeEntity(mEntity.getId());
		float a = MathUtils.PI*2/(nbBullet-1);

		for(int i = 0;i < nbBullet;i++){
			try {
				float cos = MathUtils.cos(a*i);
				float sin = MathUtils.sin(a*i);
				Bullet bullet = mSimController.createEntity(Bullet.class.getName(), 0, 0);
				bullet.setRenderer(Box2DRenderer.class.getName());
				Body src = mEntity.getBody();
				Body b = bullet.getBody();
				Vector2 pos = src.getPosition();
				pos.x += (0.1)*cos;
				pos.y += (0.1)*sin;
				b.setTransform(pos, src.getAngle());
				Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
				b.setLinearVelocity(vel);
				Temporary t = bullet.createBehavior(Temporary.class.getName());
				t.setTimer(1000f);
				} 
			catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
		}		
	}

}
