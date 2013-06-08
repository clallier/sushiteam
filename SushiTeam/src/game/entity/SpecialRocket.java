package game.entity;

import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.Sounds;
import game.Textures;
import game.behavior.DropOnDeath;

public class SpecialRocket extends Rocket{
	

	public SpecialRocket(Entity src) {
		super(src);
	}

	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer r = (TextureRenderer) getRenderer(); 
		r .setTexture(Textures.rocket);
		DropOnDeath dr = (DropOnDeath) createBehavior(new DropOnDeath());
		dr.addDrop(new LaserMine(src));
		d.setSound(Sounds.rocketHit);
	}
}
