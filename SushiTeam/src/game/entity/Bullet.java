package game.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.SimulationController;
import engine.SimulationRenderer;
import engine.behavior.tools.Collision;
import engine.entity.Entity;
import game.behavior.collision.BulletHitEffect;
import game.constants.Constants.CollideType;
import game.constants.Sounds;
import game.constants.Textures;

public class Bullet extends Projectile {
	public Vector2 lastPos;
	public float trailSize = 20;

	//PointLight l;
	
	public Bullet(float ttl,Entity src) {
		super(ttl,src);
	}
	
	public void setTrailSize(float size){
		trailSize = size;
	}

	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
	}
	@Override
	protected void initFixture() {
		setSize(1, 0.24f);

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
		//l = new PointLight(SimulationRenderer.rayHandler, 256,Color.PINK, .5f*SushiController.TILE_SIZE, 0, 0);	
		//l.attachToBody(getBody(), getSize().x/2,0);
		createBehavior(new BulletHitEffect());
	}

	@Override
	protected float getDammage() {
		return 1;
	}
	
	@Override
	public void dispose() {
		//l.remove();
		super.dispose();
	}

	public float dx = .5f;
	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(trailSize > 0){
			updateTrail(dTime);
}
	}

	private void updateTrail(float dTime) {
		if(lastPos == null)
			lastPos = getRelativePosition().cpy();
		Vector2 pos = getRelativePosition();
		float vel = getBody().getLinearVelocity().len();
		if(vel > .01){
			float time = trailSize/vel*1000;
			if(time > 400)
				time = 400; //TEST max time
			double d = Math.sqrt(Math.pow(pos.x-lastPos.x, 2)+Math.pow(pos.y-lastPos.y, 2));
			if(d > dx){
				float a = MathUtils.atan2(pos.y-lastPos.y, pos.x-lastPos.x);
				float cos = MathUtils.cos(a);
				float sin = MathUtils.sin(a);
				int n = (int) (d/dx);
				for(int i = 0;i < n;i++){
					lastPos.x += dx*cos;
					lastPos.y += dx*sin;
					Entity trail = mSimController.createParticle(new BulletTrail(time, getSize()), lastPos);
					trail.getBody().setTransform(lastPos, getBody().getAngle());
				}
			}
		}
	}


}
