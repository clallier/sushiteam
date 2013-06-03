package game.entity;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Textures;

public class ShellBullet extends Bullet {

	public ShellBullet(float ttl,Entity src) {
		super(ttl,src);
	}

	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.shell);
		d.setDestroyedOnCollision(false);
	}
	
	@Override
	protected float getDammage() {
		return 0.5f;
	}
}
