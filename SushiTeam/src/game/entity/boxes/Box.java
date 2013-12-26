package game.entity.boxes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationRenderer.Layer;
import engine.behavior.OrientedTextureRenderer;
import engine.behavior.tools.Temporary;
import engine.entity.Entity;
import game.behavior.AnimSwapper;
import game.constants.Constants;
import game.constants.Constants.CollideType;

public class Box extends Entity {

	protected OrientedTextureRenderer r;
	protected AnimSwapper swapper = null;
	protected Temporary timer;

	@Override
	protected void initFixture() {
		FixtureDef fixture = new FixtureDef();
		PolygonShape s = new PolygonShape();
		s.setAsBox(Constants.boxSize.x, Constants.boxSize.y);
		fixture.shape = s;
		fixture.filter.categoryBits = CollideType.collectable.v();
		fixture.filter.maskBits 	= (short)(CollideType.ally.v() | CollideType.enemyPath.v() | CollideType.block.v());
		getBody().createFixture(fixture);
		
		getBody().setFixedRotation(true);
		getBody().setLinearDamping(100f);
		getBody().setType(BodyType.DynamicBody);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		timer = (Temporary) createBehavior(new Temporary());
		timer.setTimer(40000);
		r = (OrientedTextureRenderer) setRenderer(new OrientedTextureRenderer());
		r.setLayer(Layer.ActorFG);
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(1,1);
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(timer.getTimer() < 5000){
			blink(dTime);
		}
		
	}
	float time = 500;
	private void blink(float dTime) {
		time -=dTime;
		if(time < 250)
			r.setColor(Color.RED);
		else
			r.setColor(Color.WHITE);
		
		if(time < 0)
			time = 500;
	}

	@Override
	public void dispose() {
		super.dispose();
	}
}
