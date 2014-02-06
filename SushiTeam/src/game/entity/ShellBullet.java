package game.entity;

import box2dLight.PointLight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationRenderer;
import engine.entity.Entity;
import game.SushiController;
import game.constants.Constants.CollideType;
import game.constants.Constants;
import game.constants.Textures;

public class ShellBullet extends Bullet {

	private PointLight light;
	private Entity root;

	public ShellBullet(float ttl,Entity root, Entity src) {
		super(ttl,src);
		this.root = root;
		setSize(6f,.60f);
	}
	float size = 0.3f;

	@Override
	protected void initFixture() {
		if(root == null)
			size *= 1.6;
		setSize(size,size);
		FixtureDef fixBullet = new FixtureDef();
		PolygonShape c = new PolygonShape();
		c.setAsBox(getSize().x/2, getSize().y/2);		
		fixBullet.shape = c;
		fixBullet.filter.categoryBits = CollideType.bullet.v();
		fixBullet.filter.maskBits 	= (short)(CollideType.enemyHit.v() | CollideType.ally.v() | CollideType.block.v());
		getBody().createFixture(fixBullet);	
		light = new PointLight(SimulationRenderer.rayHandler, Constants.lightRays, Color.GREEN, getSize().x*4*SushiController.TILE_SIZE, 0, 0);
		light.attachToBody(getBody(), 0, 0);
	}

	@Override
	protected void initActions() {
		super.initActions();
		renderer.setTexture(Textures.shell);
		Color c = Color.GREEN;
		c.a = 0.4f;
		renderer.setColor(c);
		dammage.setDestroyedOnCollision(false);
	}

	@Override
	protected float getDammage() {
		return 0.8f;
	}
	
	public float acc = 70;
	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(root != null){
			Vector2 rootp = root.getRelativePosition();
			Vector2 dir = rootp.sub(getRelativePosition());
			getBody().applyForceToCenter(dir.scl(acc), true);
		}
	}

	@Override
	public void dispose() {
		light.remove();
		super.dispose();
	}
}
