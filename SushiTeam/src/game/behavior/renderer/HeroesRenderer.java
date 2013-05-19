package game.behavior.renderer;

import engine.Entity;
import engine.OrientedAnim;
import engine.SimulationController;
import engine.behavior.OrientedTextureRenderer;
import game.Models;


public class HeroesRenderer extends OrientedTextureRenderer{
	
	private OrientedAnim texture;
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		texture = new OrientedAnim(Models.hero);
		texture.setTextureMod("weapon", new OrientedAnim(Models.gun));
		setOrientedTexture(texture);
	}

	public void setTextureMod(String string, OrientedAnim orientedTexture) {
		texture.setTextureMod(string, orientedTexture);
		
	}

}
