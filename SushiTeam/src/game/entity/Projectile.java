package game.entity;

import com.badlogic.gdx.math.Vector2;

import engine.entity.Entity;
import engine.entity.Particle;
import game.behavior.collision.Dammage;
import game.behavior.tags.AllyTag;

public abstract class Projectile extends Particle{


	private boolean ennemy;
	private boolean friendlyFire;
	int srcId = -1;

	public Projectile(float ttl,Entity src) {
		super(ttl);
		friendlyFire = false;
		if(src.hasBehaviour(AllyTag.class)){
			ennemy = false;
			srcId = src.getId();
		}else{
			ennemy = true;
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
