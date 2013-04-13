package game.entity;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.Box2DRenderer;
import engine.behavior.TextureRenderer;

public class Wall extends Entity {

	@Override
	protected void initFixture() {
		PolygonShape p = new PolygonShape();
		p.setAsBox(2.4f, 2.4f);
		getBody().createFixture(p, 1f);
		getBody().setType(BodyType.KinematicBody);
	}

	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		// *
		TextureRenderer renderer = setRenderer(TextureRenderer.class.getName());
		renderer.setTexture("building.png", 64, 128);
		/*
		 * / setRenderer(Box2DRenderer.class.getName()); //
		 */
	}

}
