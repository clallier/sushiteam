package game.entity;

import engine.behavior.TextureRenderer;
import game.Sounds;
import game.Textures;
import game.behavior.DropOnDeath;

public class SpecialRocket extends Rocket{
	

	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer r = (TextureRenderer) getRenderer(); 
		r .setTexture(Textures.rocket);
		DropOnDeath dr = (DropOnDeath) createBehavior(new DropOnDeath());
		dr.addDrop(new LaserMine());
		d.setSound(Sounds.rocketHit);
	}
}
