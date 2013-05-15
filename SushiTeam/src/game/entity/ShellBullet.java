package game.entity;

import engine.behavior.TextureRenderer;
import game.Textures;

public class ShellBullet extends Bullet {

	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.shell);
	}
}
