package game.entity;

import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import game.behavior.PheromonBeacon;
import game.behavior.collision.Drop;

public class PheromonVial extends Entity{

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(0.5f, 0.2f);
		getBody().createFixture(s,1);
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		createBehavior(PheromonBeacon.class.getName());
		Drop d = createBehavior(Drop.class.getName());
		d.addDrop(PheromonPuddle.class.getName());
	}

	
	
}
