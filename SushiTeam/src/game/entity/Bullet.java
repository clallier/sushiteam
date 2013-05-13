package game.entity;

import engine.behavior.TextureRenderer;
import game.Constants;
import game.Sounds;
import game.Textures;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.CircleShape;

public class Bullet extends Projectile{

	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(.2f);
		getBody().createFixture(c,1f);
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		d.setSound(Sounds.bulletHit);
		TextureRenderer r = setRenderer(TextureRenderer.class.getName());
		r.setTexture(Textures.bullet);
	}

	@Override
	protected float getDammage() {
		return 1;
	}

}
