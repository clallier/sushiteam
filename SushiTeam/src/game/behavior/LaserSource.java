package game.behavior;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import engine.SimulationController;
import engine.behavior.Behavior;
import engine.entity.Entity;
import engine.entity.Particle;
import game.entity.EnergyBullet;
import game.entity.Projectile;



public class LaserSource extends Behavior{
	
	private Entity src;
	public LaserSource(Entity src) {
		this.src = src;
	}

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		mEntity.getBody().setAngularVelocity(5);
	}
	
	public Entity createProjectile(Vector2 pos,float a, Projectile type,float power,float range,float deviation) {
		Particle bullet = mSimController.createParticle(type, new Vector2());
		Body b = bullet.getBody();
		b.setTransform(pos, mEntity.getAngle());
		float cos = MathUtils.cos(a);
		float sin = MathUtils.sin(a);
		Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
		b.setLinearVelocity(vel);
		bullet.setTTL(range/power);
		return bullet;
	}
	
	int nbPperStep = 5;
	@Override
	public void update(float dTime) {
		float step = MathUtils.PI*2/(nbPperStep);
		float a = 0;
		float angle = mEntity.getBody().getAngle();
		for(int i = 0;i < nbPperStep;i++){
			Vector2 pos = new Vector2(mEntity.getBody().getPosition());
			float cos = MathUtils.cos(a+angle);
			float sin = MathUtils.sin(a+angle);
			pos.add(cos*0.2f,sin*0.2f);
			createProjectile(pos,a+angle, new EnergyBullet(-1,src), 20, 10000,0);
			a+=step;
		}
		
	}
	
}
