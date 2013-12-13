package game.behavior.weapon;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import engine.message.PlaySound;
import engine.render.HotPoint;
import game.Ammo;
import game.Ammo.AmmoType;
import game.constants.Constants;
import game.constants.Models;
import game.constants.Sounds;
import game.constants.Textures;
import game.entity.Rocket;
import game.entity.SpecialRocket;

public class RocketLauncher extends Weapon{

	private float power;
	private float range;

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
		power = 20*Constants.powerScale;
		range = 100000*Constants.rangeScale;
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
	protected boolean fire() {
		Body src = mEntity.getBody();
		Vector2 pos = new Vector2(src.getPosition());
		pos.x += firePoint.getPoint(mEntity.getOrient()).x;
		pos.y += firePoint.getPoint(mEntity.getOrient()).y;
		if(special)
			createEntityProj(pos, new SpecialRocket(mEntity), power, range, 0);
		else
			createEntityProj(pos, new Rocket(mEntity), power, range, 0);
		mSimController.sendMessage(new PlaySound(Sounds.bullet));
		return true;
	}

}
