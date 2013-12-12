package game.entity.boxes;

import engine.render.OrientedAnim;
import game.Ammo;
import game.Ammo.AmmoType;
import game.behavior.AnimSwapper;
import game.behavior.collision.collectable.AmmoContainer;
import game.constants.Models;

import com.badlogic.gdx.utils.ObjectMap;

public class AmmoBox extends Box{
	private AmmoContainer container;
	private AmmoType type;

	@Override
	protected void initActions() {
		super.initActions();
		container = (AmmoContainer) createBehavior(new AmmoContainer());
		container.setAmmo(type);
		OrientedAnim animName = Models.bulletCrate;
		if(container.getAmmoType() == Ammo.AmmoType.Energy)
			animName = Models.laserCrate;
		else if(container.getAmmoType() == Ammo.AmmoType.Oil)
			animName = Models.oilCrate;
		else if(container.getAmmoType() == Ammo.AmmoType.Rocket)
			animName = Models.rocketCrate;
		else if(container.getAmmoType() == Ammo.AmmoType.Shell)
			animName = Models.shellCrate;
		r.setTexture(animName);
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		anims.put("default",animName);
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
	}

	public void setAmmo(Ammo.AmmoType type){
		this.type = type;
		if(container != null)
			container.setAmmo(type);
	}
}
