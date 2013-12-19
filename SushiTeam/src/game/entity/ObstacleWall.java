package game.entity;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.SushiController;
import game.behavior.tags.WallTAG;
import game.constants.Textures;

public class ObstacleWall extends Entity {
	
	public ObstacleWall() {
		setObstacle(true);
	}
	
	@Override
	protected void initFixture() {
		PolygonShape p = new PolygonShape();
		p.setAsBox(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
		getBody().setType(BodyType.KinematicBody);
		getBody().createFixture(p, 1f);
		setSize(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
		
		
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new WallTAG());
		
		TextureRenderer r =  (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.obstacle);
	}
}
