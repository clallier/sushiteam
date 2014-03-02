package game.entity;

import engine.behavior.OrientedTextureRenderer;
import engine.render.OrientedAnim;
import game.SushiController;
import game.constants.Constants.CollideType;
import game.constants.Constants.Environment;
import game.constants.Models;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;


public class Water extends Wall {
	
	public Water(String neighbors, Environment environment) {
		super(neighbors, environment);
	}
	
	@Override
	protected void initFixture() {
		
		FixtureDef fixture = new FixtureDef();
		float t = SushiController.TILE_SIZE/2;
		PolygonShape s = new PolygonShape();
		s.setAsBox(t, t, new Vector2(0, t/2+.2f), 0);
		fixture.shape = s;
		fixture.filter.categoryBits = CollideType.block.v();
		fixture.filter.maskBits 	= (short) (CollideType.ally.v() | CollideType.enemyPath.v() | CollideType.collectable.v());
		fixture.density 			= 1f;
		fixture.restitution 		= .2f;
		getBody().createFixture(fixture);
		getBody().setType(BodyType.KinematicBody);
		setSize(t, t);
	}
	
	@Override
	protected void initActions() {
		OrientedTextureRenderer renderer = new OrientedTextureRenderer();
		OrientedAnim anim = Models.getWaterAnim(wallType);
		renderer.setTexture(anim);
		setRenderer(renderer);
	}
}
