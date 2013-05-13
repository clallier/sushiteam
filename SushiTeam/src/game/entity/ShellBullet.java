package game.entity;

import engine.behavior.TextureRenderer;
import game.Textures;

public class ShellBullet extends Bullet {

	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		TextureRenderer r = setRenderer(TextureRenderer.class.getName());
		r.setTexture(Textures.shell);
	}
}
