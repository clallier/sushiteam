package game.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.RayCastCallback;

import engine.SimulationController;
import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.constants.Constants.CollideType;
import game.constants.Textures;

public class LaserSensor extends Entity{
	public Vector2 lastPos;
	public float trailSize = 20;
	private Entity src;
	private TextureRenderer renderer;
	private float fraction = 1;
	
	public LaserSensor(Entity src) {
		this.src = src;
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
		setSize(.8f, 0.4f);

		FixtureDef fixBullet = new FixtureDef();
		PolygonShape c = new PolygonShape();
		c.setAsBox(getSize().x/2, getSize().y/2);
		fixBullet.shape = c;
		fixBullet.restitution = 0.2f;
		fixBullet.filter.categoryBits = CollideType.bullet.v();
		fixBullet.filter.maskBits 	= (short)(CollideType.enemyHit.v() | CollideType.ally.v() | CollideType.block.v()|CollideType.explosives.v());
		fixBullet.restitution = 0f;
		getBody().createFixture(fixBullet);
	}
	
	@Override
	protected void initActions() {
		renderer =(TextureRenderer)	createBehavior(new TextureRenderer());
		renderer.setTexture(Textures.bullet);
		super.initActions();
	}

	private Entity target;
	RayCastCallback callback = new RayCastCallback() {
		@Override
		public float reportRayFixture(Fixture arg0, Vector2 arg1, Vector2 arg2,
				float arg3) {
			Entity a = (Entity) arg0.getBody().getUserData();
			if(a != null){
				System.out.println("set target " + a.getClass().getSimpleName() + " fraction " + arg3);
				if(fraction > arg3){
					target = a;
					fraction = arg3;
				}
			}
			return 1;
		}
	};
	
	public float dx = .5f;
	@Override
	public void update(float dTime) {
		super.update(dTime);
		target = null;
		fraction = 1;
		float distance = 15;
		float cos = MathUtils.cos(src.getAngle());
		float sin = MathUtils.sin(src.getAngle());
		Vector2 offset = new Vector2(cos*distance,sin*distance);
		Vector2 to =  getAbsolutePosition().cpy().add(offset);
		System.out.println("laser to " + to);
		mSimController.getWorld().rayCast(callback, getAbsolutePosition(),to);
		if(target != null){
			float x = src.getAbsolutePosition().x - target.getAbsolutePosition().x;
			float y = src.getAbsolutePosition().y - target.getAbsolutePosition().y;
			distance = (float) Math.sqrt(x*x+y*y);
		}
		setSize(distance, 0.1f);
		renderer.setSize(distance, 0.2f);
		setPosition(src.getRelativePosition().add(cos*distance/2,sin*distance/2));

	}



}
