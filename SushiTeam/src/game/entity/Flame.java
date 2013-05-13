package game.entity;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;

import engine.behavior.TextureRenderer;
import game.Constants;
import game.Textures;
import game.behavior.Acceleration;
import game.behavior.collision.Burn;

public class Flame extends Bullet{

	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		d.setSound(null);
		d.setDammage(0.1f);
		createBehavior(Burn.class.getName());
		Acceleration a = createBehavior(Acceleration.class.getName());
		a.setAcc(-1.5f);
		TextureRenderer r = setRenderer(TextureRenderer.class.getName());
		r.setTexture(Textures.oil);
		r.setColor(new Color(1,1,1,0.2f));
	}
}
