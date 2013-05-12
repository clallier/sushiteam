package game.behavior.weapon;

import engine.message.SoundMessage;
import game.Ammo;
import game.Ammo.AmmoType;
import game.Models;
import game.Sounds;
import game.Textures;
import game.behavior.Temporary;
import game.entity.Beam;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;


public class Laser extends Weapon {

	private float charge;
	private float chargeMax = 333;
	private float beamTimer = 50;

	public Laser(){
		super();
		weaponTexture = Textures.GUIlaserRifle;
		oriented = Models.laserRiffle;
	}
	
	public void setChargeMax(float chargeMax) {
		this.chargeMax = chargeMax;
	}

	@Override
	protected boolean fire() {
		Beam beam = null;
		try {
			beam = mSimController.createEntity(Beam.class.getName(), 0, 0); 
			beam.setCharge(charge/chargeMax);
			Body src = mEntity.getBody();
			Body b = beam.getBody();
			Vector2 pos = src.getPosition();
			pos.x += (mEntity.getSize().x + 1.5 + beam.getW())*MathUtils.cos(src.getAngle());
			pos.y += (mEntity.getSize().y + 1.5 + beam.getW())*MathUtils.sin(src.getAngle());
			b.setTransform(pos, src.getAngle());
			Temporary t = beam.createBehavior(Temporary.class.getName());
			t.setTimer(beamTimer);
			mSimController.sendMessage(new SoundMessage(Sounds.laser));
		} catch (InstantiationException e1) {
			e1.printStackTrace();
		} catch (IllegalAccessException e1) {
			e1.printStackTrace();
		} catch (ClassNotFoundException e1) {
			e1.printStackTrace();
		}
		return true;
	}

	@Override
	protected void cooldown() {
		super.cooldown();
		charge = 0;
	}
	
	@Override
	protected void onToggledOn() {

	}

	@Override
	protected void onToggledOff() {
		if(charge > 0 && isReloaded() && canFire()){
			fire();
			consumeAmmo((int) (getAmmoConsumed(0)));
			cooldown();
		}
	}

	@Override
	public void onUpdateWhileToggled(float dt) {
		charge+=dt;
		if(charge > chargeMax && canFire() ){
			charge = chargeMax;
			fire();
			consumeAmmo((int) (getAmmoConsumed(dt)));
			cooldown();
		}
	}


	@Override
	protected float getShotPerSec() {
		return 5;
	}


	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Energy,100,4);
		return a;
	}


	@Override
	protected int getAmmoConsumed(float dt) {
		return 10;
	}
}
