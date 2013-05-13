package game.behavior.weapon;

import engine.HotPoint;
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

public class Shotgun extends Weapon{
	public float angle = MathUtils.PI/4;
	public int nbFrag = 30;
	public float maxDist = 1;
	public float range = 12500;
	public float power = 50;
	public float speedVar = 0.5f;
	public Shotgun() {
		super();
		weaponTexture = Textures.GUIshotgun;
		oriented = Models.shotgun;
	}
	
	@Override
	protected HotPoint initFirePoint() {
		float width = mEntity.getSize().x;
		float height = mEntity.getSize().y;
		float weaponW = 3.f;
		float weaponH = 0.4f;
		Vector2 e = new Vector2(width+weaponW,height+weaponH);
		Vector2 w = new Vector2(0,0);
		Vector2 n = new Vector2(0,0);
		Vector2 s = new Vector2(0,0);
		return new HotPoint(n,s,e,w);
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
			p.x = ent.x +firePoint.getPoint(mEntity.getOrient()).x+ (d)*cos;
			p.y = ent.y +firePoint.getPoint(mEntity.getOrient()).y+ (d)*sin;
			createProjectile(p, ShellBullet.class.getName(), (float) (power*(1-MathUtils.random.nextDouble()*speedVar)), range, a);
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
