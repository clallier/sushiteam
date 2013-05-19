package game.behavior.collision;

import engine.Entity;
import engine.SimulationController;
import engine.message.SoundMessage;
import game.Constants;
import game.Sounds;
import game.behavior.Temporary;
import game.entity.Bullet;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;


public class Explode extends Collision{
	boolean triggered = false;
	int nbBullet = 30;
	Array<Bullet> bullets;
	float power = 25*Constants.baseScale.x;
	
	
	@Override
	protected void onCollisionBegin(int otherId) {
		triggered = true;
	}

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		bullets = new Array<Bullet>();
		if(Gdx.app.getType() == ApplicationType.WebGL){
			power = 80;
			nbBullet = 30;
		}
		createBullets();
	}

	private void createBullets() {
		float a = MathUtils.PI*2/(nbBullet);
		for(int i = 0;i < nbBullet;i++){
			Bullet bullet = (Bullet) mSimController.createEntity(new Bullet(), 0, 0);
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
			Temporary t = (Temporary) bullet.createBehavior(new Temporary());
			t.setTimer(400);
		}

		mSimController.sendMessage(new SoundMessage(Sounds.rocketBlast));

	}

}
