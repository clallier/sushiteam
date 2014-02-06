package game.entity;

import box2dLight.PointLight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationRenderer;
import engine.behavior.tools.Acceleration;
import engine.entity.Entity;
import game.SushiController;
import game.behavior.collision.Burn;
import game.constants.Constants.CollideType;
import game.constants.Constants;
import game.constants.Textures;

public class Flame extends Bullet{
	float size = 0.2f;


	public Flame(float ttl,Entity src) {
		super(ttl,src);
	}

	@Override
	protected void initFixture() {
		setSize(size*8, size);
		FixtureDef fixBullet = new FixtureDef();
		PolygonShape c = new PolygonShape();
		c.setAsBox(getSize().x/2, getSize().y/2);		
		fixBullet.shape = c;
		fixBullet.filter.categoryBits = CollideType.bullet.v();
		fixBullet.filter.maskBits 	= (short)(CollideType.enemyHit.v() | CollideType.ally.v());
		fixBullet.isSensor 			= true;
		getBody().createFixture(fixBullet);
	}

	PointLight l;

	@Override
	protected void initActions() {
		super.initActions();
		//Disable bullet trail
		setTrailSize(0);
		l = new PointLight(SimulationRenderer.rayHandler, Constants.lightRays, Color.RED, size*4*SushiController.TILE_SIZE, 0, 0);
		l.attachToBody(getBody(), 0, 0);
		dammage.setSound(null);
		dammage.setDammage(0.2f);
		createBehavior(new Burn());
		Acceleration a = (Acceleration) createBehavior(new Acceleration());
		a.setAcc(-1.5f);
		renderer.setTexture(Textures.oil);
		Color c = new Color(0xff8888ff);
		renderer.setColor(c);
	}
	float speed = 0.002f;
	float alpha = 0.9f;
	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(MathUtils.random() < 0.5f){
//			size+=speed*dTime;
//			alpha -= speed*dTime;
//			renderer.setSize(size*8, size);
//			renderer.getColor().a = alpha;
		}
	}

	@Override
	public void dispose() {
		super.dispose();
		l.remove();
	}
}
