package game.behavior.weapon;

import engine.entity.Entity;
import engine.entity.Particle;
import engine.message.PlaySound;
import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Sounds;
import game.constants.Textures;
import game.entity.Bullet;
import game.entity.ShellBullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class Shotgun extends Weapon{
	public float angle = MathUtils.PI/4;
	public int nbFrag = 10;
	public float maxDist = 1f;
	public float range = 3000;
	public float power = 30;
	public float speedVar = .95f;
	private float baseRange;
	private float basePower;
	public Shotgun() {
		super();
		recoil = 500;
		weaponTexture = Textures.GUIshotgun;
		oriented = Models.shotgun;
		if(Constants.hard){
			range = Constants.HShotgRange*Constants.rangeScale;
			power = Constants.HShotgPower*Constants.powerScale;
		}
		baseRange = range*Constants.rangeScale;
		basePower = power*Constants.powerScale;
	}

	@Override
	protected HotPoint initFirePoint() {
		weaponW = 1.7f;
		weaponH = 0.5f;
		return super.initFirePoint();
	}


	private Array<Bullet> getFiredBullet() {
		Array<Bullet> bullets = new Array<Bullet>();
		float a = 0;
		float d = 0;
		Vector2 ent = mEntity.getRelativePosition();
		float ma = mEntity.getAngle();

		//Beam at center
		Vector2 p = new Vector2();
		float cos = MathUtils.cos(ma+a);
		float sin = MathUtils.sin(ma+a);

		//Fragments
		int n = MathUtils.random(nbFrag-nbFrag/2)+nbFrag/2;
//		for (int i = 0;i < n;i++) {
//			a = MathUtils.random(angle)-angle/2;
//			d = MathUtils.random(maxDist); //Distance from origin
//			p = new Vector2();
//			cos = MathUtils.cos(ma+a);
//			sin = MathUtils.sin(ma+a);
//			p.x = ent.x +firePoint.getPoint(mEntity.getOrient()).x + (d)*cos;
//			p.y = ent.y +firePoint.getPoint(mEntity.getOrient()).y + (d)*sin;
//			if(special){
//				Particle e = (Projectile) createProjectile(p, new Beam(-1,4,mEntity), (float) (power*(1-MathUtils.random.nextDouble()*speedVar)), range, a);
//				e.setLocalTransform(e.getRelativePosition(), mEntity.getAngle()+a);
//			}else{
//				float var = (float) (MathUtils.random.nextDouble()*speedVar);
//				createProjectile(p, new ShellFragment(-1,mEntity), (float) (power*(1-var)), (range*(1-var))/1.5f, a);
//			}
//		}

		Entity root = null;
		for(int i = 0;i < n;i++){
			p = new Vector2();
			if(i == 0)
				a = 0;
			else
				a = MathUtils.random(angle)-angle/2;

			d = MathUtils.random()*2f;

			cos = MathUtils.cos(a);
			sin = MathUtils.sin(a);

			ShellBullet b =  new ShellBullet(-1,root,mEntity);
			if(root == null)
				root = b;
			p.x = ent.x +firePoint.getPoint(mEntity.getOrient()).x + (d)*cos;
			p.y = ent.y +firePoint.getPoint(mEntity.getOrient()).y + (d)*sin;
			Particle e = createProjectile(p, b, power, range,a);
			e.setLocalTransform(e.getRelativePosition(), mEntity.getAngle()+a);
		}

		mSimController.sendMessage( new PlaySound(Sounds.shotgun));
		return bullets;
	}

	@Override
	protected boolean fire() {
		getFiredBullet();
		return true;
	}

	@Override
	public float getShotPerSec() {
		return 3f;
	}

	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Shell,Constants.shellAmmo,4);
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
		power = basePower*4;
		setShotPerSec(getShotPerSec()*2);
	}

	@Override
	public void specialOff() {
		super.specialOff();
		range = baseRange;
		power = basePower;
		setShotPerSec(getShotPerSec());
	}

}
