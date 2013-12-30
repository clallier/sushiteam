package game.entity;

import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.entity.Entity;
import game.constants.Constants.CollideType;
import game.constants.Sounds;
import game.constants.Textures;

public class Bullet extends Projectile{
	public Bullet(float ttl,Entity src) {
		super(ttl,src);
	}
	
	@Override
	protected void initFixture() {
		setSize(1, 0.12f);

		FixtureDef fixBullet = new FixtureDef();
		PolygonShape c = new PolygonShape();
		c.setAsBox(getSize().x/2, getSize().y/2);		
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
		renderer.setSize(getSize().x, getSize().y);
	}

	@Override
	protected float getDammage() {
		return 1;
	}
	
	@Override
	public void dispose() {
		super.dispose();
	}
	
	public float maxT = 5;
	public float timer = 0;
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		timer += dTime;
		if(timer > maxT){
			timer = 0;
			mSimController.createParticle(new BulletTrail(100, getSize()), getRelativePosition());
		}
	}
}
