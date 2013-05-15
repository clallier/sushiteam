package game.entity.boxes;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.Box2DRenderer;

public class Box extends Entity {

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1, 1);
		getBody().createFixture(s,1);
		getBody().setType(BodyType.StaticBody);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		setRenderer(new Box2DRenderer());
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(1,1);
	}
	
}
