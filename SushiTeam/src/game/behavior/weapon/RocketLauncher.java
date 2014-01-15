package game.behavior.weapon;

import engine.message.PlaySound;
import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Sounds;
import game.constants.Textures;
import game.entity.LaserSensor;
import game.entity.Rocket;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

public class RocketLauncher extends Weapon{

	private float power;
	private float range;
	private LaserSensor sensor;

	@Override
	protected HotPoint initFirePoint() {
		weaponW = 2.1f;
		weaponH = 0.7f;
		return super.initFirePoint();
	}

	public RocketLauncher(){
		super();
		weaponTexture = Textures.GUIlauncher;
		oriented = Models.rocketLauncher;
		power = 0*Constants.powerScale;
		range = 20000*Constants.rangeScale;
	}

	@Override
	public float getShotPerSec() {
		return 1;
	}

	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Rocket, Constants.rocketAmmo, 3);
		return a;
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 1;
	}

	@Override
	protected void onToggledOff() {
		super.onToggledOff();
		//sensor.destroy();
	}

	@Override
	protected void onToggledOn() {
		//sensor = (LaserSensor) mSimController.registerEntity(new LaserSensor(mEntity), mEntity.getRelativePosition());
		super.onToggledOn();
	}

	@Override
	protected boolean fire() {
		Vector2 pos = new Vector2(mEntity.getRelativePosition());
		pos.x += firePoint.getPoint(mEntity.getOrient()).x;
		pos.y += firePoint.getPoint(mEntity.getOrient()).y;
		float cos = MathUtils.cos(mEntity.getAngle());
		float sin = MathUtils.sin(mEntity.getAngle());
		Rocket r = (Rocket) createEntityProj(pos, new Rocket(mEntity), power, range, 0);
		pos.x += r.getSize().x/2*cos;
		pos.y += r.getSize().x/2*sin;
		r.setPosition(pos);
		mSimController.sendMessage(new PlaySound(Sounds.bullet));
		return true;
	}

	@Override
	public void dispose() {
		super.dispose();
		if(sensor != null)
			sensor.destroy();
	}

}
