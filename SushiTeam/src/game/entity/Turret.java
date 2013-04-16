package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.Entity;

public class Turret extends Entity{

	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(1.5f);
		getBody().createFixture(c,1);
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
	}

}
