package game.entity.boxes;

import game.behavior.weapon.Weapon;

public class WeaponBox extends ConsoBox {
	
	@Override
	public
	void setWeapon(Weapon w) {
		System.out.println("create weapon " + w.getClass());
		super.setWeapon(w);
		container.setPrimary(true);
	}
}
