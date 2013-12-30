package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.behavior.TextureRenderer;
import engine.behavior.tools.Acceleration;
import engine.entity.Entity;
import game.behavior.collision.Dammage;
import game.behavior.collision.Explode;
import game.constants.Sounds;
import game.constants.Textures;

public class Rocket extends Entity{
	protected Acceleration acc;
	public Dammage d;
	public Entity src;
	
	public Rocket(Entity src){
		this.src = src;
	}
	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(0.5f, 0.25f);
		getBody().createFixture(s,1);
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(0.5f, 0.25f);		
	}

	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.rocket);
		createBehavior(new Explode(src));
		acc = (Acceleration)createBehavior(new Acceleration());
		d = (Dammage) createBehavior(new Dammage());
		d.setDammage(getDammage());
		d.setSound(Sounds.rocketHit);
		r.setSize(getSize().x, getSize().y);
	}

	protected float getDammage() {
		return 1;
	}
}
