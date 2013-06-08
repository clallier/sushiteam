package game.entity.boxes;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationRenderer.Layer;
import engine.behavior.OrientedTextureRenderer;
import engine.behavior.tools.Temporary;
import engine.entity.Entity;
import game.Constants;
import game.behavior.AnimSwapper;
import game.behavior.tags.CollectableTag;

public class Box extends Entity {

	protected OrientedTextureRenderer r;
	protected AnimSwapper swapper = null;

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(Constants.boxSize.x, Constants.boxSize.y);
		getBody().createFixture(s,1);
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
		r = (OrientedTextureRenderer) setRenderer(new OrientedTextureRenderer());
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
