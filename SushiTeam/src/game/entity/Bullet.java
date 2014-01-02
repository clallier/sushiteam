package game.entity;

import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.entity.Entity;
import game.behavior.collision.BulletHitEffect;
import game.constants.Constants.CollideType;
import game.constants.Sounds;
import game.constants.Textures;

public class Bullet extends Projectile {
	//PointLight l;
	
	public Bullet(float ttl,Entity src) {
		super(ttl,src);
	}
	
	@Override
	protected void initFixture() {
		setSize(0.8f, 0.8f);

		FixtureDef fixBullet = new FixtureDef();
		PolygonShape c = new PolygonShape();
		c.setAsBox(getSize().x/2, getSize().y/2);		
		fixBullet.shape = c;
		fixBullet.filter.categoryBits = CollideType.bullet.v();
		fixBullet.filter.maskBits 	= (short)(CollideType.enemyHit.v() | CollideType.ally.v() | CollideType.block.v());
		getBody().createFixture(fixBullet);
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		dammage.setDestroyedOnCollision(true);
		dammage.setSound(Sounds.bulletHit);
		renderer.setTexture(Textures.bullet);
		renderer.setSize(getSize().x, getSize().y);
		//l = new PointLight(SimulationRenderer.rayHandler, 256,Color.PINK, .5f*SushiController.TILE_SIZE, 0, 0);	
		//l.attachToBody(getBody(), getSize().x/2,0);
		createBehavior(new BulletHitEffect());
	}

	@Override
	protected float getDammage() {
		return 1;
	}
	
	@Override
	public void dispose() {
		//l.remove();
		super.dispose();
	}
}
