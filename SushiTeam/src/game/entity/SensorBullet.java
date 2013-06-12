package game.entity;

import engine.entity.Entity;
import game.behavior.collision.Sensor;

public class SensorBullet extends EnergyBullet{
	
	private Entity src;

	public SensorBullet(Entity src,float ttl){
		super(ttl,src);
		this.src = src;
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new Sensor(src));
	}
}
