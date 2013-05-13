package game.behavior.weapon;

import engine.HotPoint;
import engine.message.SoundMessage;
import engine.message.SoundMessage.Order;
import game.Ammo;
import game.Ammo.AmmoType;
import game.Models;
import game.Sounds;
import game.Textures;
import game.behavior.Temporary;
import game.entity.Bullet;
import game.entity.Flame;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public class FlameThrower extends Weapon{

	public float angle = MathUtils.PI/6;
	public int nbFrag = 5;
	public float maxDist = 5;
	public float timeToLive = 100;
	public float power = 30;
	
	@Override
	protected HotPoint initFirePoint() {
		float width = mEntity.getSize().x;
		float height = mEntity.getSize().y;
		float weaponW = 4.3f;
		float weaponH = 0.4f;
		Vector2 e = new Vector2(width+weaponW,height+weaponH);
		Vector2 w = new Vector2(0,0);
		Vector2 n = new Vector2(0,0);
		Vector2 s = new Vector2(0,0);
		return new HotPoint(n,s,e,w);
	}
	
	public FlameThrower(){
		super();
		weaponTexture = Textures.GUIflameThrower;
		oriented = Models.flameThrower;
	}
	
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
			p.x = ent.x + firePoint.getPoint(mEntity.getOrient()).x+d*cos; 
			p.y = ent.y + firePoint.getPoint(mEntity.getOrient()).y+d*sin;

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
			for (Bullet b  : getFiredBullet()) { //todo Particle pool
				Temporary t = b.createBehavior(Temporary.class.getName());
				t.setTimer(timeToLive);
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
	protected void onToggledOn() {
		if(isUp() && canFire())
			mSimController.sendMessage(new SoundMessage(Sounds.flameThrower, mEntity.getId(), true));
		super.onToggledOn();
	}

	@Override
	protected void onToggledOff() {
		super.onToggledOff();
			mSimController.sendMessage(new SoundMessage(Sounds.flameThrower, mEntity.getId(), Order.stop));
	}
	
	@Override
	public void onUpdateWhileToggled(float dt) {
		super.onUpdateWhileToggled(dt);
		if(canFire()){
			fire();
			cooldown();
			consumeAmmo(getAmmoConsumed(dt));
		}
		if(getAmmo().isEmpty())
			mSimController.sendMessage(new SoundMessage(Sounds.flameThrower, mEntity.getId(), Order.stop));

	}

	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Oil,150,2);
		return a;
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 1;
	}
	
	@Override
	public void dispose() {
		super.dispose();
		mSimController.sendMessage(new SoundMessage(Sounds.flameThrower, mEntity.getId(), Order.stop));
	}
	
}
