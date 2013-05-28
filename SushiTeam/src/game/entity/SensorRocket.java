package game.entity;

import com.badlogic.gdx.math.Vector2;

import engine.Entity;

import game.behavior.collision.SensorWave;

public class SensorRocket extends EnergyBullet{

	private Vector2 pos;
	private int nbWave;
	public SensorRocket(float ttl,Vector2 pos, int nbWave, Entity src) {
		super(ttl);
		this.pos = pos;
		this.src = src;
		this.nbWave = nbWave;
	}

	private Entity src;

	@Override
	protected float getDammage() {
		return 0;
	}

	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new SensorWave(nbWave,pos, src));
	}

}
