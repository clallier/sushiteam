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
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public class FlameThrower extends Weapon{

	public float angle = MathUtils.PI/6;
	public int nbFrag = 4;
	public float maxDist = 2;
	public float range = 20000;
	public float power = 100;
	private int burstTime;


	public FlameThrower(){
		super();
		weaponTexture = Textures.GUIflameThrower;
		oriented = Models.flameThrower;
		if(Constants.hard){
			range = Constants.HFthrowerRange*Constants.rangeScale;
			power = Constants.HFthrowerPower*Constants.powerScale;
		}
	}
	
	@Override
	protected HotPoint initFirePoint() {
		weaponW = 1f;
		weaponH = 0.5f;
		return super.initFirePoint();
	}
	@Override
	public float getShotPerSec() {
		return 20;
	}

	private Array<Particle> getFiredBullet() {
		Array<Particle> bullets = new Array<Particle>();
		float a = 0;
		float d = 0;
		Vector2 ent = mEntity.getBody().getPosition();
		float ma = mEntity.getAngle();
		for (int i = 0;i < nbFrag;i++) {
			a = MathUtils.random(angle)-angle/2;
			d = MathUtils.random(maxDist); //Distance from origin
			Vector2 p = new Vector2();
			float cos = MathUtils.cos(ma+a);
			float sin = MathUtils.sin(ma+a);
			p.x = ent.x + firePoint.getPoint(mEntity.getOrient()).x+d*cos; 
			p.y = ent.y + firePoint.getPoint(mEntity.getOrient()).y+d*sin;

			Flame bullet = (Flame) mSimController.createParticle(new Flame(-1,mEntity), new Vector2());
			if(bullet != null) {
				Body b = bullet.getBody();
				b.setTransform(p, mEntity.getAngle());
				Vector2 vel = new Vector2((float)(power*cos),(float)(power*sin));	
				b.setLinearVelocity(vel);
				bullets.add(bullet);
				Temporary t = (Temporary) bullet.createBehavior(new Temporary());
				t.setTimer(range/power);
			}
		}
		if(special){
			if(burstTime <= 0){
				burstTime = 400;
				for (int i = 0;i < nbFrag*5;i++) {
					a = MathUtils.random(angle)-angle/2;
					d = MathUtils.random(maxDist); //Distance from origin
					Vector2 p = new Vector2();
					float cos = MathUtils.cos(ma+a);
					float sin = MathUtils.sin(ma+a);
					p.x = ent.x + firePoint.getPoint(mEntity.getOrient()).x+d*cos; 
					p.y = ent.y + firePoint.getPoint(mEntity.getOrient()).y+d*sin;
					Particle bullet = mSimController.createParticle(new Flame(-1,mEntity), new Vector2());
					Body src = mEntity.getBody();
					Body b = bullet.getBody();
					b.setTransform(p, src.getAngle());
					Vector2 vel = new Vector2((float)(power*cos)*2,(float)(power*sin)*2);	
					b.setLinearVelocity(vel);
					bullets.add(bullet);
					Temporary t = (Temporary) bullet.createBehavior(new Temporary());
					t.setTimer(range/power*8);
				}
				mSimController.sendMessage(new PlaySound(Sounds.flameBurst));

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
		if(isUp() && canFire())
			mSimController.sendMessage(new PlaySound(Sounds.flameThrower, mEntity.getId(), true));
		super.onToggledOn();
	}

	@Override
	protected void onToggledOff() {
		super.onToggledOff();
		mSimController.sendMessage(new PlaySound(Sounds.flameThrower, mEntity.getId(), Order.stop));
	}

	@Override
	public void onUpdateWhileToggled(float dt) {
		super.onUpdateWhileToggled(dt);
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
		mSimController.sendMessage(new PlaySound(Sounds.flameThrower, mEntity.getId(), Order.stop));
		super.dispose();
	}

}
