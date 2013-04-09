package game.entity;

import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;

public class Beam extends Entity{

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(100, 1);
		getBody().createFixture(s,1.0f).setSensor(true);

	}

}
