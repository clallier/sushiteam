package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;


public class Bullet extends Projectile{
	
	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(.1f);
		getBody().createFixture(c,1f);
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		d.setSound("bullet.wav");
	}

	@Override
	protected float getDammage() {
		return 1;
	}

}
