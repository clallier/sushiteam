package game.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.entity.Entity;
import engine.message.BaseMessage;
import engine.message.CollisionMessage;
import game.constants.Constants.CollideType;
import game.constants.Textures;

public class Beam extends Bullet{

	public Beam(float ttl, Entity src) {
		super(ttl, src);
	}
	
	@Override
	protected void initFixture() {
		setSize(1f, 0.4f);
		FixtureDef fixBullet = new FixtureDef();
		PolygonShape c = new PolygonShape();
		c.setAsBox(getSize().x/2, getSize().y/2);		
		fixBullet.shape = c;
		fixBullet.filter.categoryBits = CollideType.bullet.v();
		fixBullet.filter.maskBits 	= (short)(CollideType.enemyHit.v() | CollideType.explosives.v());
		getBody().createFixture(fixBullet);
	}
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg instanceof CollisionMessage){
			System.out.println("collision on sphere");
			CollisionMessage m = (CollisionMessage) msg;
			Entity other = mSimController.getEntity(m.getOtherEntityId());
			if(other instanceof EnergySphere){
				EnergySphere s = (EnergySphere) other;
				s.explode();
			}
		}
		return super.sendMessage(msg);
	}
	
	@Override
	protected void updateTrail(float dTime) {
		if(lastPos == null){
			lastPos = getAbsolutePosition().cpy();
		}
		Vector2 pos = getAbsolutePosition();
		float vel = getBody().getLinearVelocity().len();
		Vector2 size = new Vector2(dx,dx);
		System.out.println(lastPos);
		float yvar = 5;
		if(vel > .01){
			float time = trailSize/vel*1000;
			if(time > 400)
				time = 400; //TEST max time
			double d = Math.sqrt(Math.pow(pos.x-lastPos.x, 2)+Math.pow(pos.y-lastPos.y, 2));
			dx = .2f;
			if(d > dx){
				float a = MathUtils.atan2(pos.y-lastPos.y, pos.x-lastPos.x);
				float cos = MathUtils.cos(a);
				float sin = MathUtils.sin(a);
				int n = (int) (d/dx);
				for(int i = 0;i < n;i++){
					lastPos.x += dx*cos;
					lastPos.y += dx*sin;
					float an = getBody().getAngle();
					Entity trail = mSimController.createParticle(new OscilatingTrail(time, size,dx/2*MathUtils.random()*yvar,
							an == MathUtils.PI/2 || an == MathUtils.PI/2*3,(float) (MathUtils.random()*100f)), lastPos);
					trail.getBody().setTransform(lastPos, getBody().getAngle());
				}
			}
		}
	}
	
	@Override
	public void dispose() {
//		//Show beam retraction trail
//		Vector2 pos = getRelativePosition().sub(getSize().x/2,0);
//		float dx = 0.2f;
//		Vector2 size = new Vector2(dx,dx);
//		int n = (int) (getSize().x / dx);
//		for(int i = 0 ; i < n;i++){
//			mSimController.createParticle(new OscilatingTrail(500,size,dx/2,i%2 == 0), pos);
//			pos.add(dx,0);
//		}
		super.dispose();
	}

	
	protected void initActions() {
		super.initActions();
		setTrailSize(20);
		renderer.setTexture(Textures.laser);
		renderer.setSize(getSize().x, getSize().y);
	};

}
