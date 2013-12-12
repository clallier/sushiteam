package game.entity;

import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.behavior.DropOnDeath;
import game.constants.Sounds;
import game.constants.Textures;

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
