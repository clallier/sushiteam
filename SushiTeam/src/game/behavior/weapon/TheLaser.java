package game.behavior.weapon;

import engine.entity.Entity;
import engine.entity.Entity.Orientation;
import engine.message.PlaySound;
import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.behavior.Oscilate;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Sounds;
import game.constants.Textures;
import game.entity.EnergyBullet;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

public class TheLaser extends Weapon{
	
	float t = 0;
	float p = MathUtils.PI*2;
	float power = 23;
	float range = 20000;
	float basePow = power;
	float baseRange = range;
	
	public TheLaser(){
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

	
	@Override
	protected boolean fire() {
		float init = 3;
		float amp = 100;
		float dec = 0.5f;
		if(special){
			mSimController.sendMessage(new PlaySound(Sounds.laserFireS));
		}else{
			mSimController.sendMessage(new PlaySound(Sounds.laserFireN));
			
		}
		Body src = mEntity.getBody();
		Vector2 pos = new Vector2(src.getPosition());
		pos.x += (firePoint.getPoint(mEntity.getOrient()).x);
		pos.y += (firePoint.getPoint(mEntity.getOrient()).y);
		Entity e = createProjectile(pos, new EnergyBullet(-1,mEntity), power, range,0);
		if(special){
			amp = 100;
			init = 10;
		}
		if(mEntity.getOrient() == Orientation.W || mEntity.getOrient() == Orientation.E){
			e.createBehavior(new Oscilate(pos,false, amp, dec));
			e.getBody().applyLinearImpulse(new Vector2(0,init),e.getBody().getLocalCenter(), true);
		}
		else{
			e.createBehavior(new Oscilate(pos,true, amp, dec));
			e.getBody().applyLinearImpulse(new Vector2(init,0),e.getBody().getLocalCenter(), true);
		}

		e = createProjectile(pos, new EnergyBullet(-1,mEntity), power, range,0);
		if(mEntity.getOrient() == Orientation.W || mEntity.getOrient() == Orientation.E){
			e.createBehavior(new Oscilate(pos,false, amp, dec));
			e.getBody().applyLinearImpulse(new Vector2(0,-init),e.getBody().getLocalCenter(), true);
		}
		else{
			e.createBehavior(new Oscilate(pos,true, amp, dec));
			e.getBody().applyLinearImpulse(new Vector2(-init,0),e.getBody().getLocalCenter(), true);
		}


		return true;
	}

	@Override
	public void update(float dTime) {
		t+=dTime;
		t%=p;
		super.update(dTime);
	}
	

	@Override
	public void specialOn() {
		super.specialOn();
		range = baseRange*2;
		power = basePow*4;
		setShotPerSec(getShotPerSec()*10);
	}

	@Override
	public void specialOff() {
		super.specialOff();
		range = baseRange;
		power = basePow;
		setShotPerSec(getShotPerSec());
	}

}
