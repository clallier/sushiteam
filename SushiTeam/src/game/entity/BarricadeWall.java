package game.entity;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.SushiController;
import game.behavior.Dammageable;
import game.constants.Constants.CollideType;
import game.constants.Textures;

public class BarricadeWall extends Entity {

	PolygonShape wall;
	private float height=1;
	private float width=1;
	private float speed = 10;
	private float w = 0.5f;
	private float h = 0.5f;
	public  Dammageable dammage;
	
	public void setSize(float w,float h){
		super.setSize(w, h);
		width = w;
		height = h;
		wall.setAsBox(this.w,this.h);
	}

	@Override
	protected void initFixture() {

		FixtureDef fixture = new FixtureDef();
		PolygonShape s = new PolygonShape();
		s.setAsBox(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
		fixture.shape = s;
		fixture.filter.categoryBits = CollideType.block.v();
		fixture.filter.maskBits 	= (short) (CollideType.ally.v() | CollideType.enemyPath.v() | CollideType.light.v());
		fixture.density 			= 1000f;
		fixture.restitution 		= 1f;
		getBody().createFixture(fixture);
		getBody().setType(BodyType.KinematicBody);
		
		wall = (PolygonShape) fixture.shape;
		setSize(SushiController.TILE_SIZE/2, SushiController.TILE_SIZE/2);
	}

	@Override
	protected void initActions() {
		super.initActions();
		mSimController.addObstacle(this);
		dammage = (Dammageable) createBehavior(new Dammageable());
		dammage.setValues(15, 0);
		TextureRenderer r =  (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.barricade);
		getRenderer().setmScale(w/width,h/height);
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		
		if(h < height){
			h+=speed*dTime/1000;
			if(h > height)
				h = height;
			wall.setAsBox(w, h);
			getRenderer().setmScale(w/width,h/height);
		}else{
			if(w < width){
				w +=speed*dTime/1000;
				if(w > width)
					w = width;
				wall.setAsBox(w, h);
				getRenderer().setmScale(w/width,h/height);
			}
		}
	}

}
