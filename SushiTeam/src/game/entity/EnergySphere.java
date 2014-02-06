package game.entity;

import box2dLight.PointLight;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationController;
import engine.SimulationRenderer;
import engine.behavior.TextureRenderer;
import engine.behavior.tools.Temporary;
import engine.entity.Entity;
import game.SushiController;
import game.constants.Constants.CollideType;
import game.constants.Constants;
import game.constants.Textures;

public class EnergySphere extends Entity{


	private PointLight l;
	private boolean released;
	private TextureRenderer renderer;
	private Temporary tmp;
	private Entity src;

	public EnergySphere(Entity src) {
		super();
		this.src = src;
	}

	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
	}

	@Override
	protected void initFixture() {
	}

	protected void initActions() {
		l = new PointLight(SimulationRenderer.rayHandler, Constants.lightRays, Color.BLUE, 0*SushiController.TILE_SIZE, 0, 0);	
		l.attachToBody(getBody(), 0,0);
		renderer = (TextureRenderer) setRenderer(new TextureRenderer());
		renderer.setTexture(Textures.laser);
		renderer.setColor(new Color(0xffffff33));
	};


	public void release(float ttl, Vector2 velocity){
		FixtureDef fixBullet = new FixtureDef();
		PolygonShape c = new PolygonShape();
		c.setAsBox(getSize().x/2, getSize().y/2);
		getBody().setLinearDamping(4);
		fixBullet.shape = c;
		fixBullet.filter.categoryBits = CollideType.explosives.v();
		fixBullet.filter.maskBits = (short) (CollideType.enemyHit.v() | CollideType.bullet.v());
		if(ttl > 0)
			tmp = (Temporary)createBehavior(new Temporary(ttl));
		released = true;
		getBody().createFixture(fixBullet);
		getBody().setLinearVelocity(velocity);
	}

	float max = 1;
	float maxAng = 10*MathUtils.PI;
	float maxLight = 4;
	Color lightc = Color.WHITE.cpy();

	boolean full = false;
	public void setCharge(float p) {
		setSize(p*max,p*max);
		renderer.setSize(p*max, p*max);
		getBody().setAngularVelocity(maxAng*p);
		if(p >= 1){
			full = true;
		}else{
			lightc.a = p;
			l.setColor(lightc);
			l.setDistance(maxLight*p);	
		}
	}

	float spawnRate = .05f;
	float explodeTimer = 3000;
	float speed = 20;
	
	private boolean exploding = false;
	
	public void update(float dTime) {
		super.update(dTime);
		if(released && exploding){
			float d = l.getDistance();
			if(d > maxLight*2){
				d -= .5*dTime;
				l.setDistance(d);
			}
			speed += 0.015*dTime;
		}
		if(released && MathUtils.random() < spawnRate){
			//Emit particle
			float alpha = getBody().getAngle();
			float cos = MathUtils.cos(alpha);
			float sin = MathUtils.sin(alpha);
			int s = 1;
			Vector2 offset = new Vector2(cos*s,sin*s);
			Vector2 pos = getRelativePosition().add(offset);
			ShellBullet c = (ShellBullet) mSimController.createParticle(new ShellBullet(1500, this,src), pos);
			float va = alpha + MathUtils.PI/4;
			cos = MathUtils.cos(va);
			sin = MathUtils.sin(va);
			c.getBody().setLinearVelocity(new Vector2(cos*speed,sin*speed));
			c.acc = 25;
		}
	}

	public void explode(){
		if(!exploding){
			exploding  = true;
			spawnRate = .2f;
			tmp.setTimer(explodeTimer);
			renderer.setColor(Color.BLACK);
			l.setDistance(maxLight*100);
			getBody().setLinearVelocity(new Vector2());
			getBody().setLinearDamping(100);
		}
	}

	@Override
	public void dispose() {
		super.dispose();
		l.remove();
	}
}
