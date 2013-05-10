package game.entity.boxes;

import engine.behavior.TextureRenderer;
import game.Ammo;
import game.Textures;
import game.behavior.collision.collectable.AmmoContainer;

public class AmmoBox extends Box{
	private AmmoContainer container;

	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
			container = createBehavior(AmmoContainer.class.getName());
			
			String textureName = Textures.bulletCrate;
			if(container.getAmmoType() == Ammo.AmmoType.Energy)
				textureName = Textures.laserCrate;
			else if(container.getAmmoType() == Ammo.AmmoType.Oil)
				textureName = Textures.oilCrate;
			else if(container.getAmmoType() == Ammo.AmmoType.Rocket)
				textureName = Textures.rocketCrate;
			else if(container.getAmmoType() == Ammo.AmmoType.Shell)
				textureName = Textures.shellCrate;
			
			TextureRenderer r = setRenderer(TextureRenderer.class.getName());
			r.setTexture(textureName);
	}
	
	public void setAmmo(Ammo.AmmoType type){
		container.setAmmo(type);
	}
}
