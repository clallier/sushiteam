package game.entity.boxes;

import game.behavior.collision.collectable.WeaponContainer;
import game.behavior.weapon.Weapon;

public class ConsoBox extends Box{

	WeaponContainer container;
	
	@Override
	protected void initFixture() {
		super.initFixture();
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		container = createBehavior(WeaponContainer.class.getName());
	}
	
	public void setWeapon(Weapon w){
		System.out.println("create conso " + w.getClass());
		container.setWeapon(w);
		container.setPrimary(false);
	}
}
