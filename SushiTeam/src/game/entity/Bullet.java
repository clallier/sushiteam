package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.entity.Entity;
import game.constants.Sounds;
import game.constants.Textures;

public class Bullet extends Projectile{
	public Bullet(float ttl,Entity src) {
		super(ttl,src);
	}

	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(.2f);
		getBody().createFixture(c,1f).setSensor(true);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		dammage.setDestroyedOnCollision(true);
		dammage.setSound(Sounds.bulletHit);
		renderer.setTexture(Textures.bullet);
	}

	@Override
	protected float getDammage() {
		return 1;
	}

}
