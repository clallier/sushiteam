package game.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationRenderer.Layer;
import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.SushiController;
import game.constants.Textures;
import game.constants.Constants.CollideType;

public class ObstacleWall extends Entity {
	
	public ObstacleWall() {
		setObstacle(true);
	}
	
	@Override
	protected void initFixture() {
		
		FixtureDef fixture = new FixtureDef();
		PolygonShape s = new PolygonShape();
		s.setAsBox(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
		fixture.shape = s;
		fixture.filter.categoryBits = CollideType.block.v();
		fixture.filter.maskBits 	= (short) (CollideType.ally.v() | CollideType.enemyPath.v() | CollideType.bullet.v() | CollideType.light.v());
		fixture.density 			= 1f;
		getBody().createFixture(fixture);
		getBody().setType(BodyType.KinematicBody);
		setSize(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		String textureName = Textures.obstacle;
		textureName += Integer.toString(MathUtils.random(Textures.obstacle_max));
		r.setTexture(textureName);
		r.setLayer(Layer.Actors1);
	}
}
