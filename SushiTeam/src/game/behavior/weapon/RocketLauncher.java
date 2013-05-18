package game.behavior.weapon;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import engine.HotPoint;
import engine.message.SoundMessage;
import game.Ammo;
import game.Ammo.AmmoType;
import game.Models;
import game.Sounds;
import game.Textures;
import game.entity.Rocket;

public class RocketLauncher extends Weapon{

	private int power;
	private int range;

	@Override
	protected HotPoint initFirePoint() {
		width = mEntity.getSize().x;
		height = mEntity.getSize().y;
		weaponW = 4.3f;
		weaponH = 0.4f;
		setUseAmmo(false);
		return super.initFirePoint();
	}

	public RocketLauncher(){
		super();
		weaponTexture = Textures.GUIlauncher;
		oriented = Models.rocketLauncher;
		power = 20;
		range = 100000;
	}

	@Override
	protected float getShotPerSec() {
		return 10;
	}

	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Rocket, 3, 3);
		return a;
	}

	@Override
	protected int getAmmoConsumed(float dt) {
		return 1;
	}

	@Override
	protected boolean fire() {

		Body src = mEntity.getBody();
		Vector2 pos = new Vector2(src.getPosition());
		//double cos = MathUtils.cos(src.getAngle());
		//double sin = MathUtils.sin(src.getAngle());
		pos.x += firePoint.getPoint(mEntity.getOrient()).x;
		pos.y += firePoint.getPoint(mEntity.getOrient()).y;
		createProjectile(pos, new Rocket(), power, range, 0);
		mSimController.sendMessage(new SoundMessage(Sounds.bullet));
		return true;
	}

}
