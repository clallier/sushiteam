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
import game.constants.Constants.CollideType;
import game.constants.Textures;
import game.message.DestroyWall;
import game.message.SushiMessageType;

/**
 * 
 * @author Godjam
 * 
 *  -------------
 *  | 1 | 2 | 3 |
 *  -------------
 *  | 4 | 5 | 6 |
 *  -------------
 *  | 7 | 8 | 9 |
 *  -------------
 *  
 *      -----
 *   10 | 2 | 11
 *  -------------
 *  | 4 | 5 | 6 |
 *  -------------
 *   12 | 8 | 13
 *      -----
 *     
 *    neighbors
 *      -----
 *      | 0 |
 *  -------------
 *  | 3 | X | 1 |
 *  -------------
 *      | 2 |
 *      -----
 */ 
public class Wall extends Entity {
	TextureRenderer r;
	int wallType = 8;
	
	public Wall() {
		setObstacle(true);
	}
	
	public Wall(String neighbors) {
		setObstacle(true);
		if(neighbors.matches("(01(0|1)0)"))
			this.wallType = 1;
		if(neighbors.matches("(01(0|1)1)"))
			this.wallType = 2;
		if(neighbors.matches("(00(0|1)1)"))
			this.wallType = 3;
		if(neighbors.matches("(11(0|1)0)"))
			this.wallType = 4;
		if(neighbors.matches("(1111)"))
			this.wallType = 5;
		if(neighbors.matches("(10(0|1)1)"))
			this.wallType = 6;
		if(neighbors.matches("(10(0|1)0)"))
			this.wallType = 7;
		if(neighbors.matches("(1101)"))
			this.wallType = 8;
		if(neighbors.matches("(00(0|1)0)"))
			this.wallType = 9;
		
		//System.out.println(neighbors + "=> "+wallType);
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
		s.setAsBox(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
		fixture.shape = s;
		fixture.filter.categoryBits = CollideType.block.v();
		fixture.filter.maskBits 	= (short) (CollideType.ally.v() | CollideType.enemyPath.v() | CollideType.light.v() | CollideType.collectable.v() | CollideType.bullet.v());
		fixture.density 			= 1f;
		fixture.restitution 		= .2f;
		getBody().createFixture(fixture);
		getBody().setType(BodyType.KinematicBody);
		setSize(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setOffset(0, SushiController.TILE_SIZE/2);
		String textureName = Textures.building + wallType; 
		if(wallType == 8)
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
