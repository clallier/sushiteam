package game.factory;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

import engine.SimulationController;
import engine.entity.Entity;
import game.Ammo.AmmoType;
import game.behavior.consumable.Revive;
import game.behavior.consumable.TurretKit;
import game.behavior.weapon.Weapon;
import game.constants.Constants;
import game.constants.Constants.DropType;
import game.entity.SushiHero;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.ConsoBox;
import game.entity.boxes.LifeBox;
import game.entity.boxes.WeaponBox;

public class DropFactory {
	public static void createDrop(SimulationController sim, DropType dropType, float x, float y) {
		
		// none, ammo, conso, life, revive, stim, Turret, overdrive, weapon
		if(dropType == null)  dropType = DropType.none;
		
		// ammo 
		if(dropType == DropType.ammo) {
			AmmoBox a = (AmmoBox) sim.registerEntity(new AmmoBox(), x, y);
			Array<Entity> players = sim.getPlayers();
			SushiHero h = (SushiHero) players.get(MathUtils.random(players.size-1));
			if(h.getPrimary() != null)
				a.setAmmo(h.getPrimary().getAmmo().getType());
			else
				a.setAmmo(AmmoType.Bullet);
		}
		
		// conso
		else if(dropType == DropType.conso) {
			ConsoBox b = (ConsoBox) sim.registerEntity(new ConsoBox(), x, y);
			b.setWeapon((Weapon) b.createBehavior(WeaponFactory.createRandomConso()));
		}
		
		// weapon
		else if(dropType == DropType.weapon) {
			WeaponBox c = new WeaponBox();
			int i = MathUtils.random.nextInt(Constants.weapons.size);
			DropType drop = Constants.weapons.get(i);
			c.setWeapon((Weapon)c.createBehavior(WeaponFactory.createWeapon(drop)));
			sim.registerEntity(c,x,y);	
		}
		
		// turret
		else if(dropType == DropType.TurretKit) {
			ConsoBox t = (ConsoBox) sim.registerEntity(new ConsoBox(), x, y);
			t.setWeapon((Weapon) t.createBehavior(new TurretKit()));
		}

		// revive
		else if(dropType == DropType.revive) {
			ConsoBox t = (ConsoBox) sim.registerEntity(new ConsoBox(), x, y);
			t.setWeapon((Weapon) t.createBehavior(new Revive()));
		}
		
		// life
		else if(dropType == DropType.life) {
			sim.registerEntity(new LifeBox((int) (Constants.heroHp/2)), x,y);
		}
	}
}
