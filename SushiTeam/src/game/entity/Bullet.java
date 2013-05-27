package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.behavior.TextureRenderer;
import game.Sounds;
import game.Textures;

public class Bullet extends Projectile{
	TextureRenderer r;
	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(.2f);
		getBody().createFixture(c,1f).setSensor(true);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		d.setDestroyedOnCollision(true);
		d.setSound(Sounds.bulletHit);
		r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.bullet);
	}

	@Override
	protected float getDammage() {
		return 1;
	}

}
