package game.entity.boxes;

import com.badlogic.gdx.math.Vector2;
import com.sun.xml.internal.bind.v2.runtime.reflect.opt.Const;

import engine.behavior.TextureRenderer;
import game.Ammo;
import game.Constants;
import game.Textures;
import game.behavior.collision.collectable.AmmoContainer;

public class AmmoBox extends Box{
	private AmmoContainer container;
	
	@Override
	protected void initBody(Vector2 pos) {
		super.initBody(pos);
		setmScale(Constants.baseScale);
	}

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
