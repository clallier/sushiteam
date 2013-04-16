package game.behavior.weapon;

import engine.behavior.Box2DRenderer;
import game.Ammo;
import game.Ammo.AmmoType;
import game.behavior.Temporary;
import game.entity.Bullet;
import game.state.Flame;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public class FlameThrower extends Weapon{

	public float angle = MathUtils.PI/6;
	public int nbFrag = 5;
	public float maxDist = 5;
	public float timeToLive = 500;
	public float power = 30;
	
	@Override
	protected float getShotPerSec() {
		return 20;
	}

	private Array<Flame> getFiredBullet() throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		Array<Flame> bullets = new Array<Flame>();
		float a = 0;
		float d = 0;
		Vector2 ent = mEntity.getBody().getPosition();
		float ma = mEntity.getBody().getAngle();
		for (int i = 0;i < nbFrag;i++) {
			a = MathUtils.random(angle)-angle/2;
			d = MathUtils.random(maxDist); //Distance from origin
			Vector2 p = new Vector2();
			float cos = MathUtils.cos(ma+a);
			float sin = MathUtils.sin(ma+a);
			p.x = ent.x + (d+1.5f)*cos; //1.5 = size/2
			p.y = ent.y + (d+1.5f)*sin;

			Flame bullet = mSimController.createEntity(Flame.class.getName(), 0, 0);
			Body src = mEntity.getBody();
			Body b = bullet.getBody();
			b.setTransform(p, src.getAngle());
			Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));	
			b.setLinearVelocity(vel);
			bullets.add(bullet);
		}
		
		return bullets;
	}

	@Override
	protected boolean fire() {
		try {
			for (Bullet b  : getFiredBullet()) {
				Temporary t = b.createBehavior(Temporary.class.getName());
				t.setTimer(timeToLive);
				b.setRenderer(Box2DRenderer.class.getName());
			}

		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return true;
	}

	@Override
	public void onUpdateWhileToggled(float dt) {
		super.onUpdateWhileToggled(dt);
		if(canFire()){
			fire();
			cooldown();
			consumeAmmo(getAmmoConsumed(dt));
		}
	}

	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Oil,150,2);
		a.addCharger(150);
		return a;
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 1;
	}
	
}
