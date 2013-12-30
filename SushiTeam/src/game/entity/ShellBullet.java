package game.entity;

import box2dLight.PointLight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationRenderer;
import engine.entity.Entity;
import game.SushiController;
import game.constants.Constants.CollideType;
import game.constants.Textures;

public class ShellBullet extends Bullet {

	private PointLight light;

	public ShellBullet(float ttl,Entity src) {
		super(ttl,src);
		setSize(6f,.60f);
	}

	@Override
	protected void initFixture() {
		setSize(6f,.70f);
		FixtureDef fixBullet = new FixtureDef();
		PolygonShape c = new PolygonShape();
		c.setAsBox(getSize().x/2, getSize().y/2);		
		fixBullet.shape = c;
		fixBullet.filter.categoryBits = CollideType.bullet.v();
		fixBullet.filter.maskBits 	= (short)(CollideType.enemyHit.v() | CollideType.ally.v());
		fixBullet.isSensor 			= true;
		getBody().createFixture(fixBullet);	
		light = new PointLight(SimulationRenderer.rayHandler, 256, new Color(0xFFE526cc), getSize().x/1.6f*SushiController.TILE_SIZE, 0, 0);
		light.attachToBody(getBody(), 0, 0);
	}

	@Override
	protected void initActions() {
		super.initActions();
		renderer.setTexture(Textures.laser);
		Color c = renderer.getColor();
		c.a = 0.4f;
		renderer.setColor(c);

		dammage.setDestroyedOnCollision(false);

	}

	@Override
	protected float getDammage() {
		return 0.8f;
	}

	@Override
	public void dispose() {
		light.remove();
		super.dispose();
	}
}
