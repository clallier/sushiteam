package game.entity;

import com.badlogic.gdx.math.Vector2;

import engine.entity.Entity;
import engine.entity.Particle;
import game.behavior.collision.Dammage;
import game.entity.mobs.Mob;

public abstract class Projectile extends Particle{


	protected boolean ennemy;
	protected boolean friendlyFire;
	int srcId = -1;

	public Projectile(float ttl,Entity src) {
		super(ttl);
		friendlyFire = false;
		if(src instanceof Mob) {
			ennemy = true;
		} else {
			ennemy = false;
			srcId = src.getId();
		}
	}

	public Dammage dammage;

	@Override
	protected void initActions() {
		super.initActions();
		dammage = (Dammage) createBehavior(new Dammage());
		dammage.ennemy = ennemy;
		dammage.src = srcId;
		dammage.friendlyFire = friendlyFire;
		dammage.setDammage(getDammage());
	}
	
	@Override
	protected Vector2 initSize() {
		return new Vector2(0.2f,0.2f);
	}	

	protected abstract float getDammage();	
	
}
