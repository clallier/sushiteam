package game.entity.boxes;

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
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		setRenderer(Box2DRenderer.class.getName());

	}

}
