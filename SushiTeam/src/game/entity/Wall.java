package game.entity;


import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import engine.message.BaseMessage;
import game.SushiController;
import game.behavior.tags.WallTAG;
import game.constants.Constants;
import game.constants.Textures;
import game.message.DestroyWall;
import game.message.SushiMessageType;

@SuppressWarnings("unused")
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
			Vector2 v = getAbsolutePosition();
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
		
		PolygonShape p = new PolygonShape();
		p.setAsBox(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2, 
				new Vector2(0, -SushiController.TILE_SIZE/2), 0);
		getBody().createFixture(p, 1f);
		getBody().setType(BodyType.KinematicBody);
		setSize(SushiController.TILE_SIZE, SushiController.TILE_SIZE);
		setPosition(new Vector2(
				this.getRelativePosition().x, 
				this.getRelativePosition().y + SushiController.TILE_SIZE/2));
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new WallTAG());
		r = (TextureRenderer) setRenderer(new TextureRenderer());
		String textureName = Textures.building;
		textureName += Integer.toString(MathUtils.random(Textures.building_max));
		r.setTexture(textureName);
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
