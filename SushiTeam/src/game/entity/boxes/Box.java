package game.entity.boxes;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.SimulationRenderer.Layer;
import engine.behavior.TextureRenderer;
import game.behavior.tags.CollectableTag;

public class Box extends Entity {
	
	protected TextureRenderer r;

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1, 1);
		getBody().createFixture(s,100);
		getBody().setFixedRotation(true);
		getBody().setLinearDamping(5f);
		getBody().setType(BodyType.DynamicBody);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new CollectableTag());
		r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setLayer(Layer.Actors0);
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(1,1);
	}
	
}
