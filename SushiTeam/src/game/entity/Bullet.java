package game.entity;

import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationRenderer;
import engine.behavior.tools.Collision;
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
		
		createBehavior(new Collision() {
			
			@Override
			public void update(float dTime) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			protected void onCollisionEnd(int otherId) {
			}
			
			@Override
			protected void onCollisionBegin(int otherId) {
				SimulationRenderer.particleEffect.findEmitter("hit").setPosition(getRelativePosition().x*10, getRelativePosition().y*10);
				SimulationRenderer.particleEffect.findEmitter("hit").start();
			}
		});
	}

	@Override
	protected float getDammage() {
		return 1;
	}
	
	@Override
	public void dispose() {
		super.dispose();
	}
}
