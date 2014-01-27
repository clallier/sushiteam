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

	float power = 40;
	float spherePower = 60;
	float laserPower;
	float range = 200000;
	float basePow = power;
	float baseRange = range;
	float loadCD = 8000;
	float CDTimer = loadCD;

	public LaserRifle(){
		super();
		weaponTexture = Textures.GUIlaserRifle;
		oriented = Models.laserRiffle;
	}

	@Override
	public HotPoint initFirePoint() {
		weaponW = 0f;
		weaponH = 0.5f;
		return super.initFirePoint();
	}

	@Override
	public float getShotPerSec() {
		return 3;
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
	public float loadingMax = 500;
	EnergySphere loadingSphere;
	private int sphereAmmo = 50;

	@Override
	protected boolean fire() {
		if(loadingTime < loadingMax || CDTimer < loadCD){
			loadingTime = 0;
			if(loadingSphere != null){
				loadingSphere.destroy();
				loadingSphere = null;
			}
			createProjectile(getFirePosition(), new Beam(-1, mEntity), power, baseRange, 0);
		}else{
			CDTimer = 0;
			float ttl = range/spherePower;
			float cos = MathUtils.cos(mEntity.getAngle());
			float sin = MathUtils.sin(mEntity.getAngle());
			Vector2 vel = new Vector2((float)(spherePower*cos),(float)(spherePower*sin));
			loadingSphere.release(ttl,vel);
			getAmmo().rmAmmo(sphereAmmo );
			loadingSphere = null;
		}
		return true;
	}

	@Override
	protected void onToggledOn() {
		loading = true;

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
	public void update(float dTime) {
		CDTimer += dTime;
		super.update(dTime);
	}
	
	@Override
	public void onUpdateWhileToggled(float dt) {
		if(loadingSphere == null){
			loadingSphere = new EnergySphere(mEntity);
			mSimController.registerEntity(loadingSphere, getFirePosition());
		}
		loadingSphere.setPosition(getFirePosition());
		if(loadingTime < loadingMax){
			loadingTime += dt;
		}else{
			Vector2 v = new Vector2(MathUtils.random(),MathUtils.random());
			recoil(v, recoil);
			loadingTime = loadingMax;
		}
		float p = loadingTime/loadingMax;
		loadingSphere.setCharge(p);
		if(canFire() && CDTimer < loadCD){
			fire();
			consumeAmmo(getAmmoConsumed(0));
			cooldown();
		}
	}

	@Override
	public void dispose() {
		super.dispose();
		if(loadingSphere != null)
			loadingSphere.destroy();
	}

}
