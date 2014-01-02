package game.entity;


import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationRenderer.Layer;
import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import engine.message.BaseMessage;
import game.SushiController;
import game.constants.Constants;
import game.constants.Textures;
import game.constants.Constants.CollideType;
import game.message.DestroyWall;
import game.message.SushiMessageType;

public class Wall extends Entity {
	TextureRenderer r;
	
	public Wall() {
		setObstacle(true);
	}
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		super.sendMessage(msg);
		if(msg.messageType == SushiMessageType.DestroyWall){
			DestroyWall w = (DestroyWall) msg;
			Rectangle a = w.area;
			Vector2 v = getRelativePosition();
			System.out.println(v + " " + a);
			if(a.x <= v.x && a.width+a.x >= v.x){
				if(a.y <= v.y && a.height + a.y >= v.y){
					System.out.println("destroy");
					destroy();
				}
			}
			return true;
		}
		return false;
	}
	
	@Override
	protected void initFixture() {
		
		FixtureDef fixture = new FixtureDef();
		PolygonShape s = new PolygonShape();
		s.setAsBox(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2, 
				new Vector2(0, -SushiController.TILE_SIZE/2), 0);
		fixture.shape = s;
		fixture.filter.categoryBits = CollideType.block.v();
		fixture.filter.maskBits 	= (short) (CollideType.ally.v() | CollideType.enemyPath.v() | CollideType.light.v() | CollideType.collectable.v() | CollideType.bullet.v());
		fixture.density 			= 1f;
		fixture.restitution 		= 1f;
//		getBody().createFixture(fixture);
//		getBody().setType(BodyType.KinematicBody);
		setSize(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		//createBehavior(new WallTAG());
		r = (TextureRenderer) setRenderer(new TextureRenderer());
		String textureName = Textures.building;
		textureName += Integer.toString(MathUtils.random(Textures.building_max));
		r.setTexture(textureName);
		r.setLayer(Layer.Actors1);
	}

	@Override
	protected Vector2 initSize() {
		return Constants.boxSize.cpy();
	}

	public TextureRenderer getR() {
		return r;
	}

	public void setR(TextureRenderer r) {
		this.r = r;
	}
	
}
