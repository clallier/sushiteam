package game.entity.boxes;

import engine.behavior.TextureRenderer;
import game.Textures;
import game.behavior.collision.collectable.WeaponContainer;
import game.behavior.consumable.Barricade;
import game.behavior.consumable.MineLauncher;
import game.behavior.consumable.Pheromon;
import game.behavior.consumable.Revive;
import game.behavior.consumable.TurretKit;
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
			String textureName = Textures.gunCrate;
			
			if(w instanceof FlameThrower)
				textureName = Textures.gunCrate;
			else if(w instanceof Laser)
				textureName = Textures.laserCrate;
			else if(w instanceof MiniGun)
				textureName = Textures.minigunCrate;
			else if(w instanceof RocketLauncher)
				textureName = Textures.launcherCrate;
			else if(w instanceof Shotgun)
				textureName = Textures.shotgunCrate;
			else if(w instanceof SMG)
				textureName = Textures.smgCrate;
			else if(w instanceof Barricade)
				textureName = Textures.def;
			else if(w instanceof MineLauncher)
				textureName = Textures.def;
			else if(w instanceof Pheromon)
				textureName = Textures.def;
			else if(w instanceof Revive)
				textureName = Textures.def;
			else if(w instanceof TurretKit)
				textureName = Textures.def;
			
			TextureRenderer r = setRenderer(TextureRenderer.class.getName());
			r.setTexture(textureName, 32, 32);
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
