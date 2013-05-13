package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.behavior.TextureRenderer;
import game.Sounds;
import game.Textures;
import game.behavior.Acceleration;
import game.behavior.collision.Explode;

public class Rocket extends Projectile{

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(0.5f, 0.25f);
		getBody().createFixture(s,1);
	}
	
	@Override
	protected Vector2 initSize() {
		return new Vector2(0.5f, 0.25f);		
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		TextureRenderer r = setRenderer(TextureRenderer.class.getName());
		r.setTexture(Textures.rocket);
		createBehavior(Explode.class.getName());
		createBehavior(Acceleration.class.getName());
		d.setSound(Sounds.rocketHit);
	}

	@Override
	protected float getDammage() {
		return 10;
	}
}
