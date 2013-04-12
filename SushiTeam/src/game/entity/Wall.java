package game.entity;

import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;

import engine.Entity;
import engine.behavior.Box2DRenderer;

public class Wall extends Entity {

	@Override
	protected void initFixture() {
		PolygonShape p = new PolygonShape();
		p.setAsBox(1.6f,1.6f);
		getBody().createFixture(p,1f);
		getBody().setType(BodyType.KinematicBody);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		try {
			setRenderer(Box2DRenderer.class.getName());
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

}
