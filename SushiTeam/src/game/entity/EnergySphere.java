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
import engine.message.BaseMessage;
import engine.message.CollisionMessage;
import game.SushiController;
import game.constants.Constants.CollideType;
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
		l = new PointLight(SimulationRenderer.rayHandler, 256,Color.BLUE, 0*SushiController.TILE_SIZE, 0, 0);	
		l.attachToBody(getBody(), 0,0);
		renderer = (TextureRenderer) setRenderer(new TextureRenderer());
		renderer.setTexture(Textures.laser);
		renderer.setColor(new Color(0xffffff33));
	};


	public void release(float ttl, Vector2 velocity){
		System.out.println("release sphere " + getId() + " " + mSimController.getEntity(getId()));
		FixtureDef fixBullet = new FixtureDef();
		PolygonShape c = new PolygonShape();
		c.setAsBox(getSize().x/2, getSize().y/2);		
		fixBullet.shape = c;
		fixBullet.filter.categoryBits = CollideType.explosives.v();
		fixBullet.filter.maskBits = (short) (CollideType.enemyHit.v() | CollideType.bullet.v());
		getBody().createFixture(fixBullet);

		if(ttl > 0)
			tmp = (Temporary)createBehavior(new Temporary(ttl));
		released = true;
		getBody().setLinearVelocity(velocity);
	}

	float max = 1;
	float maxAng = 10*MathUtils.PI;
	float maxLight = 4;
	Color lightc = Color.WHITE;
	
	boolean full = false;
	public void setCharge(float p) {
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
	float explodeTimer = 1500;
	
	public void update(float dTime) {
		super.update(dTime);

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
			c.getBody().setLinearVelocity(new Vector2(cos*60,sin*60));
			c.acc = 25;
		}
	}
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg instanceof CollisionMessage){
			System.out.println("collision on sphere");
			CollisionMessage m = (CollisionMessage) msg;
			Entity other = mSimController.getEntity(m.getOtherEntityId());
			if(other instanceof Beam){
				explode();
			}
		}
		return super.sendMessage(msg);
	}
	
	public void explode(){
		System.out.println("explode");
		spawnRate = 1;
		getBody().setLinearVelocity(new Vector2());
		renderer.setSize(.3f, .3f);
		tmp.setTimer(explodeTimer);
	}
	
	@Override
	public void dispose() {
		super.dispose();
		l.remove();
	}
}
