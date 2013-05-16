package game.behavior.collision.collectable;

import engine.Entity;
import engine.message.SoundMessage;
import game.Sounds;
import game.behavior.weapon.Weapon;
import game.entity.Hero;

public class WeaponContainer extends Collectable{
	Weapon weapon;
	boolean primary = true;
	@Override
	public void interact(Entity from) {
		Hero h = (Hero) from; 

		Weapon w = (Weapon) h.createBehavior(weapon);
		if(primary){
			if(h.getPrimary() != null && weapon.getClass() == h.getPrimary().getClass() ){ //Add a charger if the hero already has this weapon
				h.getPrimary().getAmmo().addCharger();
				mSimController.removeEntity(mEntity.getId());
				return;
			}
			h.setPrimaryWeapon(w);
			
		}
		else
			h.setSecondaryWeapon(w);

		mSimController.sendMessage(new SoundMessage(Sounds.take));
		System.out.println("take " + weapon.getClass().getName());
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
