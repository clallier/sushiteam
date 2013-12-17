package game.entity;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationController;
import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.behavior.Dammageable;
import game.behavior.collision.EnnemyTAG;
import game.behavior.tags.AllyTag;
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
		PolygonShape s = new PolygonShape();
		s.setAsBox(SimulationController.TILE_SIZE/2, SimulationController.TILE_SIZE/2);
		
		getBody().setLinearDamping(5f);
		getBody().setAngularDamping(2000f);
		getBody().setType(BodyType.KinematicBody);
		wall = (PolygonShape) getBody().createFixture(s ,1000).getShape();
		setSize(SimulationController.TILE_SIZE/2, SimulationController.TILE_SIZE/2);
	}

	@Override
	protected void initActions() {
		super.initActions();
		dammage = (Dammageable) createBehavior(new Dammageable());
		dammage.setValues(15, 0);
		createBehavior(new AllyTag());
		createBehavior(new EnnemyTAG());
		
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
