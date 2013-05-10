package game.behavior.renderer;

import engine.Entity;
import engine.OrientedTexture;
import engine.SimulationController;
import engine.behavior.OrientedTextureRenderer;
import game.Models;


public class HeroesRenderer extends OrientedTextureRenderer{
	
	private OrientedTexture texture;
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		texture = new OrientedTexture(Models.hero);
		texture.setTextureMod("weapon", new OrientedTexture(Models.gun));
		setOrientedTexture(texture,52,80);
	}

	public void setTextureMod(String string, OrientedTexture orientedTexture) {
		texture.setTextureMod(string, orientedTexture);
		
	}

}
