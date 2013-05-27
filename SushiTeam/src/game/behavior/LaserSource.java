package game.behavior;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import engine.Entity;
import engine.SimulationController;
import engine.behavior.Behavior;
import game.entity.EnergyBullet;



public class LaserSource extends Behavior{
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		mEntity.getBody().setAngularVelocity(5);
	}
	
	public Entity createProjectile(Vector2 pos,float a, Entity type,float power,float range,float deviation) {
		Entity bullet = mSimController.createEntity(type, 0, 0);
		Body b = bullet.getBody();
		b.setTransform(pos, mEntity.getAngle());
		float cos = MathUtils.cos(a);
		float sin = MathUtils.sin(a);
		Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));
		b.setLinearVelocity(vel);
		Temporary t = (Temporary) bullet.createBehavior(new Temporary());
		t.setTimer(range/power);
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
			System.out.println(angle);
			pos.add(cos*0.2f,sin*0.2f);
			createProjectile(pos,a+angle, new EnergyBullet(), 20, 10000,0);
			a+=step;
		}
		
	}
	
}
