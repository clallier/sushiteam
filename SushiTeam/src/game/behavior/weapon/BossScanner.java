package game.behavior.weapon;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.entity.Entity;
import engine.message.PlaySound;
import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Sounds;
import game.entity.SensorRocket;

public class BossScanner extends Weapon{
	float range = 20000;
	int nb = 3;
	private int nbWave = 3;

	public BossScanner(int nb, int wave) {
		this.nb = nb;
		this.nbWave  = wave;
	}

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
	}

	@Override
	public float getShotPerSec() {
		return 2;
	}

	@Override
	protected HotPoint initFirePoint() {
		weaponH = 1;
		weaponW = 1;
		return super.initFirePoint();
	}

	@Override
	protected Ammo initAmmo() {
		setUseAmmo(false);
		return new Ammo(AmmoType.Bullet,1,1);
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 0;
	}

	@Override
	protected boolean fire() {
		float a = mEntity.getAngle();
		for(int i = 0;i < nb;i++){
			float aa = MathUtils.random(MathUtils.PI/2)+a-MathUtils.PI/4;
			float d = MathUtils.random(10)+5;
			Vector2 pos = new Vector2(mEntity.getBody().getPosition());
			pos.x += (firePoint.getPoint(mEntity.getOrient()).x);
			pos.y += (firePoint.getPoint(mEntity.getOrient()).y);
			Vector2 tar = mEntity.getBody().getPosition().cpy().add((d+mEntity.getSize().y)*MathUtils.cos(aa),(d+mEntity.getSize().y)*MathUtils.sin(aa));
			SensorRocket r = (SensorRocket) mSimController.createParticle(new SensorRocket(d*1000/10,nbWave, mEntity,2), new Vector2());
			r.getBody().setTransform(pos, 0);
			r.getBody().applyLinearImpulse(new Vector2((tar.x-pos.x)/10,(tar.y-pos.y)/10), r.getBody().getLocalCenter(), true);
			mSimController.sendMessage(new PlaySound(Sounds.sensorRocket));

		}
		return true;
	}

}

