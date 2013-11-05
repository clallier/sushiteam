package game.behavior.weapon;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import engine.SimulationController;
import engine.behavior.tools.Acceleration;
import engine.entity.Entity;
import engine.entity.Entity.Orientation;
import engine.render.HotPoint;
import game.behavior.Oscilate;
import game.entity.EnergyBullet;

public class BossLaser extends TheLaser{
	
	private int acc;

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		setUseAmmo(false);
		power = 10f;
		acc = 5;
		range = 10000;
	}
	
	@Override
	public HotPoint initFirePoint() {
		weaponH = 4;
		return super.initFirePoint();
	}
	
	@Override
	public float getShotPerSec() {
		return 8;
	}

	
	@Override
	protected boolean fire() {
		float init = 3;
		float amp = 200;
		float dec = 0.1f;
	
		Body src = mEntity.getBody();
		Vector2 pos = new Vector2(src.getPosition());
		pos.x += (firePoint.getPoint(mEntity.getOrient()).x);
		pos.y += (firePoint.getPoint(mEntity.getOrient()).y);
		
		Entity e = createProjectile(pos, new EnergyBullet(-1,mEntity), power, range,0);
		Acceleration a = (Acceleration) e.createBehavior(new Acceleration());
		a.setAngle(mEntity.getAngle());
		a.setAcc(acc);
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
		a = (Acceleration) e.createBehavior(new Acceleration());
		a.setAngle(mEntity.getAngle());
		a.setAcc(acc);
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
	
}
