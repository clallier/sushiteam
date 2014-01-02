package game.behavior.weapon;

import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Textures;
import game.entity.Beam;
import game.entity.EnergySphere;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

public class LaserRifle extends Weapon{

	float power = 60;
	float spherePower = 6;
	float laserPower;
	float range = 30000;
	float basePow = power;
	float baseRange = range;

	public LaserRifle(){
		super();
		weaponTexture = Textures.GUIlaserRifle;
		oriented = Models.laserRiffle;
	}

	@Override
	public HotPoint initFirePoint() {
		weaponW = 2.0f;
		weaponH = 0.5f;
		return super.initFirePoint();
	}

	@Override
	public float getShotPerSec() {
		return 10;
	}

	@Override
	protected Ammo initAmmo() {
		return new Ammo(AmmoType.Energy,Constants.laserAmmo,2);
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 3;
	}

	public boolean loading = false;
	public float loadingTime = 0;
	public float loadingMin = 300;
	public float loadingMax = 500;
	EnergySphere loadingSphere;

	@Override
	protected boolean fire() {
		if(loadingTime < loadingMin){
			loadingSphere.destroy();
			createProjectile(getFirePosition(), new Beam(-1, mEntity), power, baseRange, 0);
		}else{
			float ttl = range/spherePower;
			float cos = MathUtils.cos(mEntity.getAngle());
			float sin = MathUtils.sin(mEntity.getAngle());
			Vector2 vel = new Vector2((float)(spherePower*cos),(float)(spherePower*sin));
			loadingSphere.release(ttl,vel);
		}
		return true;
	}

	@Override
	protected void onToggledOn() {
		loading = true;
		loadingSphere = new EnergySphere(mEntity);
		mSimController.registerEntity(loadingSphere, getFirePosition());
	}

	public Vector2 getFirePosition(){
		Vector2 pos = new Vector2(mEntity.getRelativePosition());
		pos.add(firePoint.getPoint(mEntity.getOrient()));
		return pos;
	}

	@Override
	protected void onToggledOff() {
		fire();
		loadingTime = 0;

	}

	@Override
	public void onUpdateWhileToggled(float dt) {
		loadingSphere.setPosition(getFirePosition());
		if(loadingTime < loadingMax){
			loadingTime += dt;
		}else{
			loadingTime = loadingMax;
		}
		float p = loadingTime/loadingMax;
		loadingSphere.setCharge(p);
	}


}
