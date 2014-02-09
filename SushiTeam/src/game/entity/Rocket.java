package game.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationRenderer.Layer;
import engine.behavior.TextureRenderer;
import engine.behavior.tools.Acceleration;
import engine.entity.Entity;
import game.behavior.collision.Dammage;
import game.behavior.collision.Explode;
import game.behavior.collision.FOV;
import game.constants.Textures;
import game.constants.Constants.CollideType;

public class Rocket extends Entity{
	protected Acceleration acc;
	public Dammage d;
	public Entity src;
	public FOV fov;
	protected float thrust = 1000;
	protected Entity target;

	public Rocket(Entity src){
		this.src = src;
	}

	@Override
	protected void initFixture() {
		
		// Main shape
		FixtureDef fixBullet = new FixtureDef();
		PolygonShape s = new PolygonShape();
		s.setAsBox(.1f,.1f);
		fixBullet.shape = s;
		fixBullet.filter.categoryBits = CollideType.bullet.v();
		fixBullet.filter.maskBits 	= (short)(CollideType.bullet.v() | CollideType.ally.v() | CollideType.block.v());//|CollideType.explosives.v());
		fixBullet.restitution = 0f;
		getBody().createFixture(fixBullet);

		//FOV
		PolygonShape fov = createFov(10, MathUtils.PI/8);
		getBody().createFixture(fov,1).setSensor(true);
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(.8f, 0.4f);
	}

	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		Explode e = (Explode) createBehavior(new Explode(src));
		e.setAskSensor(false);
		r.setTexture(Textures.rocket);
		r.setSize(getSize().x, getSize().y);
		r.setLayer(Layer.Actors);
		fov = (FOV) createBehavior(new FOV());
	}

	protected float getDammage() {
		return 1;
	}


	@Override
	public void update(float dTime) {
		super.update(dTime);
		
		if(target == null){
			Entity e = mSimController.getEntity(fov.getFirstTarget());
			if(e != null){
				target = e;
			}else{
				return;
			}
		}
		
		Vector2 pos = target.getRelativePosition();
		Vector2 dir = pos.sub(getRelativePosition());
		float angle = MathUtils.atan2(dir.y, dir.x);	
		float cos = MathUtils.cos(angle);
		float sin = MathUtils.sin(angle);

		Vector2 force = new Vector2(cos*thrust,sin*thrust);
		float velocityAngle = MathUtils.atan2(getBody().getLinearVelocity().y, getBody().getLinearVelocity().x);
		setLocalTransform(getRelativePosition(), velocityAngle);
		getBody().applyForceToCenter(force, true);
	}
}
