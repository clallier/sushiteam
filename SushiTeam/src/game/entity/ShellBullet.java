package game.entity;

import engine.entity.Entity;
import game.constants.Textures;

public class ShellBullet extends Bullet {

	public ShellBullet(float ttl,Entity src) {
		super(ttl,src);
	}

	@Override
	protected void initActions() {
		super.initActions();
		renderer.setTexture(Textures.shell);
		dammage.setDestroyedOnCollision(false);
	}
	
	@Override
	protected float getDammage() {
		return 0.8f;
	}
}
