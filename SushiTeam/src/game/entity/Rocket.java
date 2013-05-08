package game.entity;

import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.behavior.Box2DRenderer;
import game.Sounds;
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
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		setRenderer(Box2DRenderer.class.getName());
		createBehavior(Explode.class.getName());
		createBehavior(Acceleration.class.getName());
		d.setSound(Sounds.rocketHit);
	}

	@Override
	protected float getDammage() {
		return 10;
	}
}
