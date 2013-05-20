package game.entity.boxes;

import game.Textures;
import game.behavior.collision.collectable.LifeContainer;

public class LifeBox extends Box{

	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new LifeContainer());
		
		r.setTexture(Textures.shellCrate);

	}
	
}
