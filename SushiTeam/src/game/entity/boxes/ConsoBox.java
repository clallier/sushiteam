package game.entity.boxes;

import engine.render.OrientedAnim;
import game.behavior.AnimSwapper;
import game.behavior.collision.collectable.WeaponContainer;
import game.behavior.consumable.Barricade;
import game.behavior.consumable.Consumable;
import game.behavior.consumable.MineLauncher;
import game.behavior.consumable.Pheromon;
import game.behavior.consumable.Revive;
import game.behavior.consumable.TurretKit;
import game.behavior.weapon.FlameThrower;
import game.behavior.weapon.MiniGun;
import game.behavior.weapon.RocketLauncher;
import game.behavior.weapon.SMG;
import game.behavior.weapon.Shotgun;
import game.behavior.weapon.TheLaser;
import game.behavior.weapon.Weapon;
import game.constants.Models;

import com.badlogic.gdx.utils.ObjectMap;

public class ConsoBox extends Box{

	WeaponContainer container;
	
	public ConsoBox(){
		super();
		container = new WeaponContainer();
	}
	
	@Override
	protected void initFixture() {
		super.initFixture();
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		container = (WeaponContainer) createBehavior(container);
		if(container.getWeapon() != null){
			OrientedAnim animName = createTexture(container.getWeapon());
			r.setTexture(animName);
			ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
			anims.put("default",animName);
			swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
			swapper.setMod("shadow", Models.shadow);
		}

	}

	protected static OrientedAnim createTexture(Weapon w){
		OrientedAnim animName = Models.gunCrate;

		if(w instanceof FlameThrower)
			animName = Models.flameThrowerCrate;
		else if(w instanceof TheLaser)
			animName = Models.rifleCrate;
		else if(w instanceof MiniGun)
			animName = Models.minigunCrate;
		else if(w instanceof RocketLauncher)
			animName = Models.launcherCrate;
		else if(w instanceof Shotgun)
			animName = Models.shotgunCrate;
		else if(w instanceof SMG)
			animName = Models.smgCrate;
		else if(w instanceof Barricade)
			animName = Models.barricadeCrate;
		else if(w instanceof MineLauncher)
			animName = Models.mineCrate;
		else if(w instanceof Pheromon)
			animName = Models.pheromonCrate;
		else if(w instanceof Revive)
			animName = Models.defibCrate;
		else if(w instanceof TurretKit)
			animName = Models.turretkitCrate;

		return animName;
	}
	
	public void setWeapon(Weapon w){
		Consumable c = (Consumable) w ;
		c.add(1);
		container.setWeapon(w);
		container.setPrimary(false);
		if(r != null)
			createTexture(w);
	}
}
