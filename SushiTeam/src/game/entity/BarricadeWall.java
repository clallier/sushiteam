package game.entity;

import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Textures;
import game.behavior.Dammageable;
import game.behavior.tags.WallTAG;

public class BarricadeWall extends Entity {

	PolygonShape wall;

	public void setSize(float w,float h){
		super.setSize(w, h);
		wall.setAsBox(w,h);
	}

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1, 1);
		getBody().setLinearDamping(5f);
		getBody().setAngularDamping(2000f);
		getBody().setType(BodyType.DynamicBody);
		wall = (PolygonShape) getBody().createFixture(s ,1000).getShape();
	}

	@Override
	protected void initActions() {
		Dammageable b = (Dammageable) createBehavior(new Dammageable());
		b.setValues(200, 0); //rock solid !
		
		createBehavior(new WallTAG());
		TextureRenderer r =  (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.barricade);
	}
}
