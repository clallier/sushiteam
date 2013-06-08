package game.entity;

import com.badlogic.gdx.math.Vector2;

import engine.entity.Entity;
import game.behavior.DropOnDeath;

public class SensorRocket extends EnergyBullet{
	private Entity src;
	private int nbWave;
	
	public SensorRocket(float ttl, int nbWave, Entity src,int scale) {
		super(ttl,src);
		this.scale = scale;
		this.src = src;
		this.nbWave = nbWave;
	}

	@Override
	protected float getDammage() {
		return 0;
	}

	@Override
	protected void initActions() {
		super.initActions();
		DropOnDeath d = new DropOnDeath();
		createBehavior(d);
		d.addDrop(new SensorWaveEntity(src,nbWave));
		renderer.setmScale(new Vector2(scale,scale));
	}

}
