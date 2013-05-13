package game.behavior.weapon;

import engine.message.SoundMessage;
import game.Ammo;
import game.Ammo.AmmoType;
import game.Models;
import game.Sounds;
import game.Textures;
import game.entity.Bullet;
import game.entity.ShellBullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
//import game.Sounds;

public class Shotgun extends Weapon{
	public float angle = MathUtils.PI/6;
	public int nbFrag = 30;
	public float maxDist = 4;
	public float range = 7500;
	public float power = 50;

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
			createProjectile(p, ShellBullet.class.getName(), power, range, a);
		}
		mSimController.sendMessage( new SoundMessage(Sounds.shotgun));
		return bullets;
	}

	@Override
	protected boolean fire() {
		try {
			getFiredBullet();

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
