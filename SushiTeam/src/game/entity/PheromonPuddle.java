package game.entity;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import game.behavior.PheromonBeacon;
import game.behavior.Temporary;

public class PheromonPuddle extends Entity {

	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(0.3f);
		getBody().createFixture(c,1);
		getBody().setType(BodyType.StaticBody);
	}

	
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		setRenderer(Box2DRenderer.class.getName());
		Temporary t = createBehavior(Temporary.class.getName());
		t.setTimer(6000);
		createBehavior(PheromonBeacon.class.getName());
	}
}
