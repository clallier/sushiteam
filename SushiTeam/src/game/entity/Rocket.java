package game.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.behavior.TextureRenderer;
import game.Sounds;
import game.Textures;
import game.behavior.Acceleration;
import game.behavior.collision.Explode;

public class Rocket extends Projectile{

	private Acceleration acc;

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
		createBehavior(new Explode());
		acc = (Acceleration)createBehavior(new Acceleration());
		d.setSound(Sounds.rocketHit);
	}

	@Override
	public void update(float dTime) {
		super.update(dTime);
		Vector2 v = getBody().getLinearVelocity();
		float a = 0;
		if(Math.abs(v.x) > Math.abs(v.y)){
			if(v.x > 0)
				a = 0;
			if(v.x < 0)
				a = MathUtils.PI;
		}else{
			if(v.y > 0)
				a = MathUtils.PI/2;
			if(v.y < 0)
				a = MathUtils.PI*3/2;
		}
		acc.setAngle(a);
		System.out.println(a);

	}

	@Override
	protected float getDammage() {
		return 5;
	}
}
