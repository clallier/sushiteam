package game.entity;

import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;

public class Container extends Entity {

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(16, 16);
		getBody().createFixture(s,1);
	}

}
