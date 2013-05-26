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
import game.entity.SpecialRocket;

public class RocketLauncher extends Weapon{

	private float power;
	private float range;

	@Override
	protected HotPoint initFirePoint() {
		width = mEntity.getSize().x/2;
		height = 0;
		weaponW = 2.1f;
		weaponH = 0.5f;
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
	public float getShotPerSec() {
		return 1;
	}

	@Override
	protected Ammo initAmmo() {
		Ammo a = new Ammo(AmmoType.Rocket, 7, 3);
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
		pos.x += firePoint.getPoint(mEntity.getOrient()).x;
		pos.y += firePoint.getPoint(mEntity.getOrient()).y;
		if(special)
			createProjectile(pos, new SpecialRocket(), power, range, 0);
		else
			createProjectile(pos, new Rocket(), power, range, 0);
		mSimController.sendMessage(new SoundMessage(Sounds.bullet));
		return true;
	}

}
