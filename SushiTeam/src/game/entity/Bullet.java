package game.entity;

import box2dLight.PointLight;

import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;

import engine.entity.Entity;
import game.constants.Constants.CollideType;
import game.constants.Sounds;
import game.constants.Textures;

public class Bullet extends Projectile{
	PointLight light;
	public Bullet(float ttl,Entity src) {
		super(ttl,src);
	}
	
	@Override
	protected void initFixture() {
		FixtureDef fixBullet = new FixtureDef();
		CircleShape c = new CircleShape();
		c.setRadius(.2f);
		
		fixBullet.shape = c;
		fixBullet.filter.categoryBits = CollideType.bullet.v();
		fixBullet.filter.maskBits 	= (short)(CollideType.enemyHit.v() | CollideType.ally.v());
		fixBullet.isSensor 			= true;
		getBody().createFixture(fixBullet);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		dammage.setDestroyedOnCollision(true);
		dammage.setSound(Sounds.bulletHit);
		renderer.setTexture(Textures.bullet);
	}

	@Override
	protected float getDammage() {
		return 1;
	}

}
