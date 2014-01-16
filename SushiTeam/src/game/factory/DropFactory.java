package game.factory;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

import engine.SimulationController;
import engine.entity.Entity;
import game.behavior.consumable.Revive;
import game.behavior.stim.SpecialModeStim;
import game.behavior.stim.SpeedStim;
import game.behavior.weapon.Weapon;
import game.constants.Constants;
import game.constants.Constants.DropType;
import game.entity.SushiHero;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.ConsoBox;
import game.entity.boxes.LifeBox;
import game.entity.boxes.StimBox;
import game.entity.boxes.WeaponBox;

public class DropFactory {
	public static void createDrop(SimulationController sim, DropType dropType, float x, float y) {
		
		// none, ammo, conso, life, revive, stim, Turret, overdrive, weapon
		if(dropType == null)  dropType = DropType.none; //no crash if dropType == null 
		
		// ammo 
		if(dropType == DropType.ammo) {
			AmmoBox a = (AmmoBox) sim.registerEntity(new AmmoBox(), x, y);
			Array<Entity> players = sim.getPlayers();
			SushiHero h = (SushiHero) players.get(MathUtils.random(players.size-1));
			int r = MathUtils.random(h.weapons.values().size());
			int i = 0;
			for (Weapon w : h.getWeapons()) {
				if(i == r)
					a.setAmmo(w.getAmmo().getType());
			}
		}
		
		// conso
		else if(dropType == DropType.conso) {
			ConsoBox box = WeaponFactory.createConsoBox(WeaponFactory.createRandomConso());
			sim.registerEntity(box, x, y);
		}
		
		// weapon
		else if(dropType == DropType.weapon) {
			int i = MathUtils.random.nextInt(Constants.weapons.size);
			DropType drop = Constants.weapons.get(i);
			WeaponBox box = WeaponFactory.createWeaponBox(WeaponFactory.createWeapon(drop));
			sim.registerEntity(box, x, y);	
		}

		// revive
		else if(dropType == DropType.revive) {
			ConsoBox t = (ConsoBox) sim.registerEntity(new ConsoBox(), x, y);
			t.setWeapon((Weapon) t.createBehavior(new Revive()));
		}
		
		// life
		else if(dropType == DropType.life) {
			sim.registerEntity(new LifeBox((int) (Constants.healbox)), x,y);
		}
		
		// overdrive
		else if (dropType == DropType.overdrive) {
			StimBox s = new StimBox();
			s.setStim(new SpecialModeStim());
			sim.registerEntity(s, x, y);
		}
		
		// stimpack
		else if (dropType == DropType.stim) {
			StimBox s = new StimBox();
			s.setStim(new SpeedStim());
			sim.registerEntity(s, x, y);
		}
		
		// not random weapon : DualGun, SMG, MiniGun, FlameThrower, Laser, RocketLauncher, Shotgun, 
		else if (DropType.WeaponDrop.contains(dropType)) {
			WeaponBox box = WeaponFactory.createWeaponBox(WeaponFactory.createWeapon(dropType));
			sim.registerEntity(box, x, y);
		}
		
		// not random conso : TurretKit, Pheromon, Barricade, MineLauncher
		else if (DropType.ConsoDrop.contains(dropType)) {
			ConsoBox box = WeaponFactory.createConsoBox(WeaponFactory.createConso(dropType));
			sim.registerEntity(box, x, y);
		}
		
		// none
	}
}
