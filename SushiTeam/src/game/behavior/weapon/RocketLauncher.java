package game.behavior.weapon;

import com.badlogic.gdx.math.MathUtils;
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
		float width = mEntity.getSize().x;
		float height = mEntity.getSize().y;
		float weaponW = 4.3f;
		float weaponH = 0.4f;
		Vector2 e = new Vector2(width+weaponW,height+weaponH);
		Vector2 w = new Vector2(0,0);
		Vector2 n = new Vector2(0,0);
		Vector2 s = new Vector2(0,0);
		return new HotPoint(n,s,e,w);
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
		return 1;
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
		try {
			Body src = mEntity.getBody();
			Vector2 pos = src.getPosition();
			double cos = MathUtils.cos(src.getAngle());
			double sin = MathUtils.sin(src.getAngle());
			pos.x += firePoint.getPoint(mEntity.getOrient()).x;
			pos.y += firePoint.getPoint(mEntity.getOrient()).y;
			createProjectile(pos, Rocket.class.getName(), power, range, 0);
			mSimController.sendMessage(new SoundMessage(Sounds.bullet));
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return true;
	}

}
