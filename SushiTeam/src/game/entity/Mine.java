package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import game.behavior.collision.Explode;


public class Mine extends Entity{

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1f, 1f);
		getBody().createFixture(s,1);
		getBody().setType(BodyType.KinematicBody);
		CircleShape c = new CircleShape();
		c.setRadius(4);
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {

		super.initActions();
		setRenderer(Box2DRenderer.class.getName());
		createBehavior(Explode.class.getName());
	}

}
