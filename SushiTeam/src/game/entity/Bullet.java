package game.entity;

import box2dLight.PointLight;

import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.entity.Entity;
import game.constants.Sounds;
import game.constants.Textures;

public class Bullet extends Projectile{
	PointLight light;
	public Bullet(float ttl,Entity src) {
		super(ttl,src);
	}
	
	@Override
	protected void initFixture() {
		PolygonShape c = new PolygonShape();
		c.setAsBox(0.5f,0.15f);
		
		Fixture f = getBody().createFixture(c,1f);
		f.setSensor(true);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		dammage.setDestroyedOnCollision(true);
		dammage.setSound(Sounds.bulletHit);
		renderer.setTexture(Textures.bullet);
		renderer.setSize(1.5f, 0.25f);
	}

	@Override
	protected float getDammage() {
		return 1;
	}

}
