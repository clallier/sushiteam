package game.factory;

import game.Constants;
import game.Constants.ConsoDrop;
import game.Constants.WeaponDrop;
import game.behavior.consumable.Barricade;
import game.behavior.consumable.MineLauncher;
import game.behavior.consumable.Pheromon;
import game.behavior.consumable.Revive;
import game.behavior.consumable.TurretKit;
import game.behavior.weapon.DualGun;
import game.behavior.weapon.FlameThrower;
import game.behavior.weapon.Gun;
import game.behavior.weapon.MiniGun;
import game.behavior.weapon.RocketLauncher;
import game.behavior.weapon.SMG;
import game.behavior.weapon.Shotgun;
import game.behavior.weapon.TheLaser;
import game.behavior.weapon.Weapon;

import com.badlogic.gdx.math.MathUtils;

public class WeaponFactory {

	public static Weapon createWeapon(WeaponDrop w) {
		if(w == WeaponDrop.DualGun)
			return new DualGun();
		else if(w == WeaponDrop.FlameThrower)
			return new FlameThrower();
		else if(w == WeaponDrop.Laser)
			return new TheLaser();
		else if(w == WeaponDrop.MiniGun)
			return new MiniGun();
		else if(w == WeaponDrop.RocketLauncher)
			return new RocketLauncher();
		else if(w == WeaponDrop.Shotgun)
			return new Shotgun();
		else if(w == WeaponDrop.SMG)
			return new SMG();
		
		else return new Gun();
	}
	
	public static Weapon createConso (ConsoDrop c) {
		if(c == ConsoDrop.Barricade)
			return new Barricade();
		else if(c == ConsoDrop.MineLauncher)
			return new MineLauncher();
		else if(c == ConsoDrop.Pheromon)
			return new Pheromon();
		else if(c == ConsoDrop.Revive)
			return new Revive();
		else return new TurretKit();
	}
	
	public static Weapon createRandomConso() {
		int r = MathUtils.random.nextInt(Constants.ConsoDrop.values().length);
		return createConso(Constants.ConsoDrop.values()[r]);
	}
	
	public static Weapon createConso(int i) {
		ConsoDrop d = ConsoDrop.TurretKit;
		
		if( i<Constants.ConsoDrop.values().length)
			d = Constants.ConsoDrop.values()[i];
		
		return createConso(d);
	}
}
