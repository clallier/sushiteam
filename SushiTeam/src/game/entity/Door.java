package game.entity;

import engine.behavior.TextureRenderer;
import engine.render.Anim;
import game.SushiController;
import game.constants.Textures;


public class Door extends Wall {
	Anim anim;
	boolean isInversed; 
	
	public Door() {
		super();
		anim = new Anim(a, textures, framerate);
		isInversed = false;
	}
	
	@Override
	protected void initActions() {
		r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setOffset(0, SushiController.TILE_SIZE/2);
		String textureName = Textures.door;
		r.setTexture(textureName);
	}
}
