package game.behavior.weapon;

import engine.HotPoint;
import engine.message.SoundMessage;
import game.Ammo;
import game.Ammo.AmmoType;
import game.Constants;
import game.Models;
import game.Sounds;
import game.Textures;
import game.entity.Bullet;
import game.entity.ShellBullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.utils.Array;

public class Shotgun extends Weapon{
	public float angle = MathUtils.PI/4;
	public int nbFrag = 20;
	public float maxDist = 2;
	public float range = 3000;
	public float power = 30;
	public float speedVar = 0.5f;
	private float baseRange;
	public Shotgun() {
		super();
		weaponTexture = Textures.GUIshotgun;
		oriented = Models.shotgun;
		if(Constants.hard){
			range = Constants.HShotgRange;
			power = Constants.HShotgPower;
		}
		baseRange = range;
	}

	@Override
	protected HotPoint initFirePoint() {
		width = mEntity.getSize().x/2;
		height = 0;
		weaponW = 1.7f;
		weaponH = 0.4f;
		return super.initFirePoint();
	}


	private Array<Bullet> getFiredBullet() {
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
			if(special){
				Bullet b = (Bullet) createProjectile(p, new ShellBullet(), (float)
						(power*(1-MathUtils.random.nextDouble()*speedVar)), range*2, a);
				b.d.setDestroyedOnCollision(false);
				b.getBody().setLinearDamping(0.1f);
				Fixture f = b.getBody().getFixtureList().get(0);
				f.setRestitution(0.7f);
				f.setSensor(false);
			}else
				createProjectile(p, new ShellBullet(), (float) (power*(1-MathUtils.random.nextDouble()*speedVar)), range, a);
		}
		mSimController.sendMessage( new SoundMessage(Sounds.shotgun));
		return bullets;
	}

	@Override
	protected boolean fire() {
		getFiredBullet();
		return true;
	}

	@Override
	public float getShotPerSec() {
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

	@Override
	public void specialOn() {
		super.specialOn();
		range = baseRange*10;
	}

	@Override
	public void specialOff() {
		super.specialOff();
		range = baseRange;
	}

}
