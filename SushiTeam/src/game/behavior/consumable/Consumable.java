package game.behavior.consumable;

import engine.SimulationController;
import engine.entity.Entity;
import engine.render.HotPoint;
import game.Ammo;
import game.behavior.weapon.Weapon;

public abstract class Consumable extends Weapon{
	int number = 1;

	public void select(){
		fire();
	}
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		setUseAmmo(false);
	}

	@Override
	protected HotPoint initFirePoint() {
		return new HotPoint(null,null,null,null);
	}

	@Override
	public float getShotPerSec() {
		return 1;
	}

	@Override
	protected Ammo initAmmo() {
		return null;
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 0;
	}

	@Override
	protected boolean fire() {
		if(number > 0){
			if(use()){
				number--;
				return true;
			}
		}
		return false;
	}

	@Override
	public void specialOff() {

	}

	public void specialOn() {

	};

	protected abstract boolean use();

	public int getNumber() {
		// TODO Auto-generated method stub
		return number;
	}

	public void add(int n) {
		number +=n;	
	}

}
