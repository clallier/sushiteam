package game.entity.boxes;

import engine.behavior.TextureRenderer;
import game.Ammo;
import game.behavior.collision.collectable.AmmoContainer;

public class AmmoBox extends Box{
	private AmmoContainer container;

	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
			container = createBehavior(AmmoContainer.class.getName());
			
			String textureName = "crate_ammo";
			if(container.getAmmoType() == Ammo.AmmoType.Energy)
				textureName = "crate_cell";
			else if(container.getAmmoType() == Ammo.AmmoType.Oil)
				textureName = "crate_oil";
			else if(container.getAmmoType() == Ammo.AmmoType.Rocket)
				textureName = "crate_rocket";
			else if(container.getAmmoType() == Ammo.AmmoType.Shell)
				textureName = "crate_shell";
			
			TextureRenderer r = setRenderer(TextureRenderer.class.getName());
			r.setTexture(textureName, 32, 32);
			
	}
	
	public void setAmmo(Ammo.AmmoType type){
		System.out.println("create ammo " +type);
		container.setAmmo(type);
	}
}
