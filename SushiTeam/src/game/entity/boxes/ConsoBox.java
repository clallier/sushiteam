package game.entity.boxes;

import engine.behavior.TextureRenderer;
import game.behavior.collision.collectable.WeaponContainer;
import game.behavior.consumable.Barricade;
import game.behavior.consumable.MineLauncher;
import game.behavior.consumable.Pheromon;
import game.behavior.consumable.Revive;
import game.behavior.consumable.TurretKit;
import game.behavior.weapon.DualGun;
import game.behavior.weapon.FlameThrower;
import game.behavior.weapon.Laser;
import game.behavior.weapon.MiniGun;
import game.behavior.weapon.RocketLauncher;
import game.behavior.weapon.SMG;
import game.behavior.weapon.Shotgun;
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
		//super.initActions();
		container = createBehavior(WeaponContainer.class.getName());
	}

	protected void createTexture(Weapon w){
		try {
			String textureName = "crate_gun";
			if(w instanceof DualGun)
				textureName = "crate_dual";
			else if(w instanceof FlameThrower)
				textureName = "crate_flamethrower";
			else if(w instanceof Laser)
				textureName = "crate_laser";
			else if(w instanceof MiniGun)
				textureName = "crate_gatling";
			else if(w instanceof RocketLauncher)
				textureName = "crate_rocketlauncher";
			else if(w instanceof Shotgun)
				textureName = "crate_shotgun";
			else if(w instanceof SMG)
				textureName = "crate_riffle";
			else if(w instanceof Barricade)
				textureName = "crate_barricade";
			else if(w instanceof MineLauncher)
				textureName = "crate_minelauncher";
			else if(w instanceof Pheromon)
				textureName = "crate_pheromon";
			else if(w instanceof Revive)
				textureName = "crate_defib";
			else if(w instanceof TurretKit)
				textureName = "crate_turret";

			TextureRenderer r = setRenderer(TextureRenderer.class.getName());
			r.setTexture(textureName, 40, 40);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setWeapon(Weapon w){
		System.out.println("create conso " + w.getClass());
		container.setWeapon(w);
		container.setPrimary(false);
		createTexture(w);
	}
}
