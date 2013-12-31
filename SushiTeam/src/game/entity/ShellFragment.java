package game.entity;

import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.entity.Entity;
import game.constants.Constants.CollideType;
import game.constants.Textures;

public class ShellFragment extends Bullet {

	public ShellFragment(float ttl,Entity src) {
		super(ttl,src);
	}

	@Override
	protected void initFixture() {
		float size = .15f;
		setSize(size*10,size);
		setTrailSize(3);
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
		renderer.setTexture(Textures.shell);
		dammage.setDestroyedOnCollision(false);
	}
	
	@Override
	protected float getDammage() {
		return 0.8f;
	}
}
