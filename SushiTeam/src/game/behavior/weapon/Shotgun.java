package game.behavior.weapon;

import engine.message.SoundMessage;
import game.Ammo;
import game.Ammo.AmmoType;
import game.Models;
import game.Sounds;
import game.Textures;
import game.behavior.Temporary;
import game.entity.Bullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;
//import game.Sounds;

public class Shotgun extends Weapon{
	public float angle = MathUtils.PI/6;
	public int nbFrag = 30;
	public float maxDist = 4;
	public float timeToLive = 280;
	public float power = 30;

	public Shotgun() {
		super();
		weaponTexture = Textures.GUIshotgun;
		oriented = Models.shotgun;
	}
	
	private Array<Bullet> getFiredBullet() throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		Array<Bullet> bullets = new Array<Bullet>();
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
			p.x = ent.x + (d+mEntity.getSize().x+1)*cos; //1.5 = size/2
			p.y = ent.y + (d+mEntity.getSize().y+1)*sin;

			Bullet bullet = mSimController.createEntity(Bullet.class.getName(), 0, 0);
			Body src = mEntity.getBody();
			Body b = bullet.getBody();
			b.setTransform(p, src.getAngle());
			Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));	
			b.setLinearVelocity(vel);
			bullets.add(bullet);
		}
		mSimController.sendMessage( new SoundMessage(Sounds.shotgun));
		return bullets;
	}

	@Override
	protected boolean fire() {
		System.out.println(mEntity.getBody().getPosition());
		try {
			for (Bullet b  : getFiredBullet()) {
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
	protected float getShotPerSec() {
		return 1;
	}

	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Shell,8,4);
		return a;
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 1;
	}

}
