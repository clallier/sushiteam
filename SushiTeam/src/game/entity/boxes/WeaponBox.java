package game.entity.boxes;

import game.behavior.weapon.Weapon;

public class WeaponBox extends ConsoBox {
	
	@Override
	protected void initActions() {
		super.initActions();
		timer.setTimer(180000);
	}
	
	@Override
	public
	void setWeapon(Weapon w) {
		super.setWeapon(w);
		container.setPrimary(true);
	}
}
