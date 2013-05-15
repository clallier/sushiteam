package game.entity.boxes;

import engine.behavior.TextureRenderer;
import game.Ammo;
import game.Constants;
import game.Textures;
import game.behavior.collision.collectable.AmmoContainer;

import com.badlogic.gdx.math.Vector2;

public class AmmoBox extends Box{
	private AmmoContainer container;
	
	@Override
	protected void initBody(Vector2 pos) {
		super.initBody(pos);
		setmScale(Constants.baseScale);
	}

	@Override
	protected void initActions() {
			container = (AmmoContainer) createBehavior(new AmmoContainer());
			
			String textureName = Textures.bulletCrate;
			if(container.getAmmoType() == Ammo.AmmoType.Energy)
				textureName = Textures.laserCrate;
			else if(container.getAmmoType() == Ammo.AmmoType.Oil)
				textureName = Textures.oilCrate;
			else if(container.getAmmoType() == Ammo.AmmoType.Rocket)
				textureName = Textures.rocketCrate;
			else if(container.getAmmoType() == Ammo.AmmoType.Shell)
				textureName = Textures.shellCrate;
			
			TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
			r.setTexture(textureName);
	}
	
	public void setAmmo(Ammo.AmmoType type){
		container.setAmmo(type);
	}
}
