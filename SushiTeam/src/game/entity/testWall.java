package game.entity;

import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.behavior.Dammageable;
import game.constants.Textures;

public class TestWall extends Entity {

	PolygonShape wall;
	public  Dammageable dammage;
	float w = 0.8f, h = 0.8f;

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		setSize(w, h);
		s.setAsBox(w*0.8f,h*0.8f);
		
		getBody().setLinearDamping(5f);
		getBody().setAngularDamping(2000f);
		getBody().setType(BodyType.KinematicBody);
		wall = (PolygonShape) getBody().createFixture(s ,1000).getShape();
	}

	@Override
	protected void initActions() {
		super.initActions();
		setObstacle(true);
		dammage = (Dammageable) createBehavior(new Dammageable());
		dammage.setValues(15, 0);
		
		TextureRenderer r =  (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.barricade);
		r.setSize(2*w,2*h);
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
	}

}
