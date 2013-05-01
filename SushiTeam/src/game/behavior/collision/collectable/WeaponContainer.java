 package game.behavior.collision.collectable;

import engine.Entity;
import game.behavior.weapon.Weapon;
import game.entity.Hero;

public class WeaponContainer extends Collectable{
	Weapon weapon;
	boolean primary = true;
	@Override
	public void interact(Entity from) {
		Hero h = (Hero) from; //TODO Nop
		try {
			Weapon w = h.createBehavior(weapon.getClass().getName());
			if(primary)
				h.setPrimaryWeapon(w);
			else
				h.setSecondaryWeapon(w);
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		System.out.println("remove " + mEntity.getId());
		mSimController.removeEntity(mEntity.getId());
	}

	public Weapon getWeapon() {
		return weapon;
	}

	public void setWeapon(Weapon weapon) {
		this.weapon = weapon;
	}

	public boolean isPrimary() {
		return primary;
	}

	public void setPrimary(boolean primary) {
		this.primary = primary;
	}

	@Override
	protected void onCollisionBegin(int otherId) {
		
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		
	}

	@Override
	public void update(float dTime) {
		
	}
	
}
