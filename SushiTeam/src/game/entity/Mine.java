package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.behavior.OrientedTextureRenderer;
import engine.entity.Entity;
import game.behavior.collision.Explode;
import game.constants.Models;


public class Mine extends Entity{
	
	Entity src;
	
	public Mine(Entity src){
		this.src =src;
	}

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1f, 1f);
		getBody().createFixture(s,1);
		getBody().setType(BodyType.KinematicBody);
		CircleShape c = new CircleShape();
		c.setRadius(4);
	}
	
	@Override
	protected Vector2 initSize() {
		return new Vector2(1,1);
	}
	
	@Override
	protected void initActions(){
		super.initActions();
		OrientedTextureRenderer r = (OrientedTextureRenderer) setRenderer(new OrientedTextureRenderer());
		r.setTexture(Models.mine);
		createBehavior(new Explode(src));
	}
	
	

}
