package game.entity.boxes;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.SimulationRenderer.Layer;
import engine.behavior.TextureRenderer;
import game.Constants;
import game.behavior.Temporary;
import game.behavior.tags.CollectableTag;

public class Box extends Entity {
	
	protected TextureRenderer r;

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(Constants.boxSize.x, Constants.boxSize.y);
		getBody().createFixture(s,10);
		getBody().setFixedRotation(true);
		getBody().setLinearDamping(100f);
		getBody().setType(BodyType.DynamicBody);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		Temporary t = (Temporary) createBehavior(new Temporary());
		t.setTimer(40000);
		createBehavior(new CollectableTag());
		r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setLayer(Layer.ActorBG);
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(1,1);
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
	}
	
	@Override
	public void dispose() {
		super.dispose();
	}
}
