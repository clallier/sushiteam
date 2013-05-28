package game.entity;

import game.behavior.collision.Dammage;

import com.badlogic.gdx.math.Vector2;

public abstract class Projectile extends Particle{


	public Projectile(float ttl) {
		super(ttl);
	}

	public Dammage d;

	@Override
	protected void initActions() {
		super.initActions();
		d = (Dammage) createBehavior(new Dammage());
		d.setDammage(getDammage());
	}
	
	@Override
	protected Vector2 initSize() {
		return new Vector2(0.2f,0.2f);
	}	

	protected abstract float getDammage();	
	
}
