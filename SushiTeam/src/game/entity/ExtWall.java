package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.Textures;
import game.behavior.tags.WallTAG;

public class ExtWall extends Entity{
	PolygonShape wall;
	private TextureRenderer r;

	public void setSize(float w,float h){
		super.setSize(w, h);
		wall.setAsBox(w,h);
		r.setmScale(new Vector2(w/0.1f,h/0.1f));
	}

	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(1, 1);
		getBody().setType(BodyType.KinematicBody);
		wall = (PolygonShape) getBody().createFixture(s , 10).getShape();
	}

	@Override
	protected void initActions() {
		createBehavior(new WallTAG());
		r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.laser);
	}



}
