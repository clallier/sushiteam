package game.entity;

import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import engine.entity.Entity;
import game.constants.Constants.CollideType;
import game.constants.Textures;

public class Beam extends Bullet{

	public Beam(float ttl, Entity src) {
		super(ttl, src);
	}
	
	@Override
	protected void initFixture() {
		setSize(3.2f, 0.4f);
		FixtureDef fixBullet = new FixtureDef();
		PolygonShape c = new PolygonShape();
		c.setAsBox(getSize().x/2, getSize().y/2);		
		fixBullet.shape = c;
		fixBullet.filter.categoryBits = CollideType.bullet.v();
		fixBullet.filter.maskBits 	= (short)(CollideType.enemyHit.v() | CollideType.explosives.v());
		getBody().createFixture(fixBullet);
	}
	
	protected void initActions() {
		super.initActions();
		renderer.setTexture(Textures.laser);
		renderer.setSize(getSize().x, getSize().y);
	};

}
