package game.entity;

import engine.Entity;
import game.behavior.collision.Dammage;

public abstract class Projectile extends Entity{

	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
X		try {
			Dammage d = createBehavior(Dammage.class.getName());
			d.setDammage(getDammage());
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	protected abstract float getDammage();	
	
}
