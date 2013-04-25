package game.entity.boxes;

import game.behavior.weapon.Weapon;

public class WeaponBox extends ConsoBox {
	
	@Override
	public
	void setWeapon(Weapon w) {
		super.setWeapon(w);
		container.setPrimary(true);
	}
}
