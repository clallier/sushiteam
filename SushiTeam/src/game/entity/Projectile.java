package game.entity;

import engine.Entity;
import game.behavior.collision.Dammage;
import game.behavior.tags.AllyTag;

import com.badlogic.gdx.math.Vector2;

public abstract class Projectile extends Particle{


	private boolean ennemy;
	private boolean friendlyFire;

	public Projectile(float ttl,Entity src) {
		super(ttl);
		friendlyFire = false;
		if(src.hasBehaviour(AllyTag.class)){
			ennemy = false;
		}else{
			ennemy = true;
		}
	}

	public Dammage d;

	@Override
	protected void initActions() {
		super.initActions();
		d = (Dammage) createBehavior(new Dammage());
		d.ennemy = ennemy;
		d.friendlyFire = friendlyFire;
		d.setDammage(getDammage());
	}
	
	@Override
	protected Vector2 initSize() {
		return new Vector2(0.2f,0.2f);
	}	

	protected abstract float getDammage();	
	
}
