package game.behavior.weapon;

import engine.behavior.tools.Temporary;
import engine.entity.Particle;
import engine.message.PlaySound;
import engine.message.PlaySound.Order;
import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Sounds;
import game.constants.Textures;
import game.entity.Flame;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class FlameThrower extends Weapon{

	public float angle = MathUtils.PI/64;
	public float currentAngle = 0;

	public int nbFrag = 1;
	public float maxDist = 0.0f;
	public float range = 20000;
	public float power = 100;
	public float currenRange;
	public float rangeVar = 20000;
	public float speed = 0.5f;
	public float sgn = 1;
	private int burstTime;


	public FlameThrower(){
		super();
		weaponTexture = Textures.GUIflameThrower;
		oriented = Models.flameThrower;
		if(Constants.hard){
			range = Constants.HFthrowerRange*Constants.rangeScale;
			power = Constants.HFthrowerPower*Constants.powerScale;
		}
		currenRange = range;
	}

	@Override
	protected HotPoint initFirePoint() {
		weaponW = 0.4f;
		weaponH = 0.4f;
		return super.initFirePoint();
	}
	@Override
	public float getShotPerSec() {
		return 60;
	}

	private Array<Particle> getFiredBullet() {
		Array<Particle> bullets = new Array<Particle>();
		float a = 0;
		float d = 0;
		Vector2 ent = mEntity.getRelativePosition();
		float ma = mEntity.getAngle();
		for (int i = 0;i < nbFrag;i++) {
			updateFlameAngle();
			a = currentAngle-angle/2;
			d = MathUtils.random(maxDist); //Distance from origin
			Vector2 p = new Vector2();
			float cos = MathUtils.cos(ma+a);
			float sin = MathUtils.sin(ma+a);
			p.x = ent.x + firePoint.getPoint(mEntity.getOrient()).x+d*cos; 
			p.y = ent.y + firePoint.getPoint(mEntity.getOrient()).y+d*sin;

			Flame bullet = (Flame) mSimController.createParticle(new Flame(-1,mEntity), new Vector2());
			if(bullet != null) {
				bullet.setLocalTransform(p.add(new Vector2(bullet.getSize().x/2*cos,bullet.getSize().x/2*sin)), ma + a);
				Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));	
				bullet.getBody().setLinearVelocity(vel.add(mEntity.getBody().getLinearVelocity()));
				bullets.add(bullet);
				Temporary t = (Temporary) bullet.createBehavior(new Temporary());
				t.setTimer(currenRange/power);
			}
		}

		return bullets;
	}

	@Override
	protected boolean fire() {
		getFiredBullet();
		return true;
	}

	@Override
	protected void onToggledOn() {
		if(isUp() && canFire()){
			currentAngle = angle/2;
			mSimController.sendMessage(new PlaySound(Sounds.flameThrower, mEntity.getId(), true));
		}
		super.onToggledOn();
	}

	@Override
	protected void onToggledOff() {
		super.onToggledOff();
		mSimController.sendMessage(new PlaySound(Sounds.flameThrower, mEntity.getId(), Order.stop));
	}

	public float rangeAcc = 1;
	public float rangeSpeed = 0.1f;
	public float burst = 0.03f;
	public float burstVar =1;
	@Override
	public void onUpdateWhileToggled(float dt) {
		super.onUpdateWhileToggled(dt);
		currenRange += rangeVar*rangeSpeed*rangeAcc;
		if(currenRange > range+rangeVar){
			currenRange = range+rangeVar;
			rangeAcc = -0.1f;
		}
		if(currenRange < range){
			currenRange = range;
			if(MathUtils.random() < burst)
				rangeAcc = 1 + MathUtils.random(burstVar);
		}
		
		if(burstTime >0 ){
			burstTime -= dt;
		}
		if(canFire()){
			fire();
			cooldown();
			consumeAmmo(getAmmoConsumed(dt));
		}
		if(getAmmo().isEmpty())
			mSimController.sendMessage(new PlaySound(Sounds.flameThrower, mEntity.getId(), Order.stop));
	}

	private void updateFlameAngle() {
		currentAngle += sgn*speed*1/60f;
		if(currentAngle > angle){
			sgn*=-1;
			currentAngle = angle;
		}
		if(currentAngle < 0){
			sgn*=-1;
			currentAngle = 0;
		}
	}

	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Oil,Constants.oilAmmo,2);
		return a;
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 1;
	}

	@Override
	public void dispose() {

		if(mSimController != null)
			mSimController.sendMessage(new PlaySound(Sounds.flameThrower, mEntity.getId(), Order.stop));
		super.dispose();
	}

	boolean p = false;
	boolean pp = false;

	@Override
	public void update(float dTime) {
		super.update(dTime);

	}
}

