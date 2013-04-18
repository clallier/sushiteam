package game.behavior.collision.collectable;

import engine.Entity;
import game.behavior.weapon.Weapon;
import game.entity.Hero;

public class PrimaryWeaponContainer extends Collectable{
	Weapon primary;
	
	@Override
	public void interact(Entity from) {
	}

	@Override
	protected void onCollisionBegin(int otherId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub
		
	}
	
}
