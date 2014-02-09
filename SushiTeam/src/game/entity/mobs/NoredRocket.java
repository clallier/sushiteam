package game.entity.mobs;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.entity.Entity;
import game.constants.Constants.CollideType;
import game.entity.Rocket;

public class NoredRocket extends Rocket {

	public NoredRocket(Entity src) {
		super(src);
	}

	@Override
	protected void initFixture() {
		super.initFixture();

		// Main shape
		FixtureDef fixBullet = new FixtureDef();
		PolygonShape s = new PolygonShape();
		s.setAsBox(.1f,.1f);
		fixBullet.shape = s;
		fixBullet.filter.categoryBits = CollideType.enemyBullet.v();
		fixBullet.filter.maskBits 	= (short)(CollideType.bullet.v() | CollideType.ally.v() | CollideType.block.v());//|CollideType.explosives.v());
		fixBullet.restitution = 0f;
		getBody().createFixture(fixBullet);

		//FOV
		PolygonShape fov = createFov(10, MathUtils.PI/8);
		getBody().createFixture(fov,1).setSensor(true);
	}
	
	public void setTarget(Entity target) {
		this.target = target;
	}
	
	public void setThrust(float thrust) {
		this.thrust = thrust;
	}
}
