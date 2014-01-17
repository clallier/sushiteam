package game.factory;

import game.behavior.consumable.Barricade;
import game.behavior.consumable.MineLauncher;
import game.behavior.consumable.Pheromon;
import game.behavior.consumable.Revive;
import game.behavior.consumable.TurretKit;
import game.behavior.weapon.DualGun;
import game.behavior.weapon.FlameThrower;
import game.behavior.weapon.Gun;
import game.behavior.weapon.LaserRifle;
import game.behavior.weapon.MiniGun;
import game.behavior.weapon.RocketLauncher;
import game.behavior.weapon.SMG;
import game.behavior.weapon.Shotgun;
import game.behavior.weapon.Weapon;
import game.constants.Constants.DropType;
import game.entity.boxes.ConsoBox;
import game.entity.boxes.WeaponBox;

import com.badlogic.gdx.math.MathUtils;

public class WeaponFactory {

	public static Weapon createWeapon(DropType w) {
		if(w == DropType.Gun)
			return new Gun();
		if(w == DropType.DualGun)
			return new DualGun();
		else if(w == DropType.FlameThrower)
			return new FlameThrower();
		else if(w == DropType.Laser)
			return new LaserRifle();
		else if(w == DropType.MiniGun)
			return new MiniGun();
		else if(w == DropType.RocketLauncher)
			return new RocketLauncher();
		else if(w == DropType.Shotgun)
			return new Shotgun();
		else if(w == DropType.SMG)
			return new SMG();
		
		else return new Gun();
	}
	
	public static Weapon createConso (DropType c) {
		if(c == DropType.revive)
			return new Revive();
		if(c == DropType.Barricade)
			return new Barricade();
		else if(c == DropType.MineLauncher)
			return new MineLauncher();
		else if(c == DropType.Pheromon)
			return new Pheromon();
		else return new TurretKit();
	}
	
	public static Weapon createRandomConso() {
		int r = MathUtils.random.nextInt(DropType.ConsoDrop.size());
		return createConso((DropType) DropType.ConsoDrop.toArray()[r]);
	}
	
	public static Weapon createConso(int i) {
		DropType d = DropType.TurretKit;
		
		if( i < DropType.ConsoDrop.size())
			d = (DropType) DropType.ConsoDrop.toArray()[i];
		
		return createConso(d);
	}
	
	public static WeaponBox createWeaponBox(Weapon w) {
		WeaponBox box = new WeaponBox();
		box.setWeapon(w);
		return box;
	}

	public static ConsoBox createConsoBox(Weapon w) {
		ConsoBox box = new ConsoBox();
		box.setWeapon((Weapon) box.createBehavior(w));
		return box;
	}
}
