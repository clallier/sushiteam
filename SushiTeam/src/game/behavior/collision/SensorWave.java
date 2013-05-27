package game.behavior.collision;

import engine.Entity;
import engine.SimulationController;
import engine.message.SoundMessage;
import game.Sounds;
import game.behavior.Temporary;
import game.entity.Bullet;
import game.entity.Projectile;
import game.entity.SensorBullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public class SensorWave extends Explode{
	Vector2 loc;
	int nbWave = 3;
	float range = 5000;
	float power = 5;
	float time = 0;
	Array<Array<Projectile>> waves = new Array<Array<Projectile>>();
	private Entity src; 
	
	public SensorWave(int nbWave, Vector2 loc,Entity src) {
		super();
		this.loc = loc;
		this.src = src;
		this.nbWave = nbWave;
	}
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		nbBullet = 5;
		super.init(entity, simController);
		mEntity.getBody().setAngularVelocity(5);
	}
	
	protected void createProj() {
		float a = MathUtils.PI*2/(nbBullet);
		float angle = mEntity.getBody().getAngle();
		for(int i = 0;i < nbBullet;i++){
			Bullet bullet = (Bullet) mSimController.createEntity(new SensorBullet(src), 0, 0);
			bullet.getBody().setActive(false);
			Body b = bullet.getBody();
			Vector2 pos = new Vector2();
			float cos = MathUtils.cos(a*i+angle);
			float sin = MathUtils.sin(a*i+angle);
			pos.x += (1)*cos;
			pos.y += (1)*sin;
			Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
			b.setLinearVelocity(vel);
			b.setTransform(pos, a+angle);
			bullets.add(bullet);
		} 
	}
	
	@Override
	protected void createBullets() {
		for(int i = 0;i < nbWave;i++){
			createProj();
			waves.add(bullets);
			bullets = new Array<Projectile>();
		}
	}
	
	@Override
	protected void explode() {
		for (Projectile bullet : waves.removeIndex(0)) {
			bullet.getBody().setActive(true);
			Body b = bullet.getBody();
			Body src = mEntity.getBody();
			Vector2 pos = src.getPosition();
			pos.add(b.getPosition());
			b.setTransform(pos, mEntity.getAngle());
			Temporary t = (Temporary) bullet.createBehavior(new Temporary());
			t.setTimer(400);
		}
		mSimController.sendMessage(new SoundMessage(Sounds.rocketBlast));

	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		time -= dTime;
		
		if(mEntity.getBody().getPosition().dst(loc) < 0.1f && nbWave > 0 && time <= 0){
			mEntity.getBody().setLinearVelocity(0,0);
			explode();
			nbWave--;
			time = 400;
		}
		if(nbWave <= 0){
			mSimController.removeEntity(mEntity.getId());
		}
	}
	
	
}
