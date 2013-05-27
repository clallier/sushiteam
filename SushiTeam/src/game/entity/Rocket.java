package game.entity;

import engine.behavior.TextureRenderer;
import game.Sounds;
import game.Textures;
import game.behavior.Acceleration;
import game.behavior.collision.Explode;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;

public class Rocket extends Projectile{

	protected Acceleration acc;
	protected TextureRenderer r;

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
	protected void initActions() {
		super.initActions();
		r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.rocket);
		createBehavior(new Explode());
		acc = (Acceleration)createBehavior(new Acceleration());
		d.setSound(Sounds.rocketHit);
	}


	@Override
	protected float getDammage() {
		return 5;
	}
}
