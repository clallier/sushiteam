package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.Entity;

public class Wall extends Entity {

	@Override
	protected void initFixture() {
		CircleShape p = new CircleShape();
		p.setRadius(16);
		getBody().createFixture(p,1f);
	}

}
