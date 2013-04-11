package game.entity;

import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;

import engine.Entity;

public class Wall extends Entity {

	@Override
	protected void initFixture() {
		PolygonShape p = new PolygonShape();
		p.setAsBox(16,16);
		getBody().createFixture(p,1f);
		getBody().setType(BodyType.KinematicBody);
	}

}
