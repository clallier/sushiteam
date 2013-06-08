package game.entity;

import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.entity.Entity;

public class Container extends Entity {

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1.6f, 1.6f);
		getBody().createFixture(s,1f);
	}

}
