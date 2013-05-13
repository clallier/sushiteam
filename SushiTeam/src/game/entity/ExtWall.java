package game.entity;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Textures;

public class ExtWall extends Entity{
	PolygonShape wall;
	
	public void setSize(float w,float h){
		super.setSize(w, h);
		wall.setAsBox(w,h);
	}
	
	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1, 1);
		getBody().setType(BodyType.KinematicBody);
		wall = (PolygonShape) getBody().createFixture(s , 10).getShape();
	}
	
	@Override
	protected void initActions() throws InstantiationException ,IllegalAccessException ,ClassNotFoundException {
		TextureRenderer r =  setRenderer(TextureRenderer.class.getName());
		r.setTexture(Textures.barricade);
	}

	
	
}
