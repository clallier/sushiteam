package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Constants;
import game.Textures;
import game.behavior.collision.Explode;


public class Mine extends Entity{
	
	@Override
	protected void initBody(Vector2 pos) {
		super.initBody(pos);
		setmScale(Constants.baseScale);
	}

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1f, 1f);
		getBody().createFixture(s,1);
		getBody().setType(BodyType.KinematicBody);
		CircleShape c = new CircleShape();
		c.setRadius(4);
	}
	
	@Override
	protected Vector2 initSize() {
		return new Vector2(1,1);
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {

		super.initActions();
		TextureRenderer r = setRenderer(TextureRenderer.class.getName());
		r.setTexture(Textures.mine);
		createBehavior(Explode.class.getName());
	}

}
