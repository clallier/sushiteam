package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Textures;
import game.behavior.PheromonBeacon;
import game.behavior.collision.Drop;

public class PheromonVial extends Entity{

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1f, 0.2f);
		getBody().createFixture(s,1);
	}
	
	@Override
	protected Vector2 initSize() {
		return new Vector2(1f, 0.2f);
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		TextureRenderer r = setRenderer(TextureRenderer.class.getName());
		r.setTexture(Textures.def);
		createBehavior(PheromonBeacon.class.getName());
		Drop d = createBehavior(Drop.class.getName());
		d.addDrop(PheromonPuddle.class.getName());
	}

	
	
}
