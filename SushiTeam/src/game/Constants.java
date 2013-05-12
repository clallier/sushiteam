package game;

import game.behavior.consumable.Barricade;
import game.behavior.consumable.MineLauncher;
import game.behavior.consumable.Pheromon;
import game.behavior.consumable.Revive;
import game.behavior.consumable.TurretKit;
import game.behavior.weapon.DualGun;
import game.behavior.weapon.FlameThrower;
import game.behavior.weapon.Laser;
import game.behavior.weapon.MiniGun;
import game.behavior.weapon.RocketLauncher;
import game.behavior.weapon.SMG;
import game.behavior.weapon.Shotgun;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class Constants {
	public static final Vector2 heroSize = new Vector2(1.3f,2.0f);
	public static final Vector2 boxSize = new Vector2(2f,2f);
	public static final Vector2 buildinSize = new Vector2(1.6f,1.6f);
	
	// scales
	public static final Vector2 baseScale = new Vector2(2f,2f);

	/*Graphics*/
	public static final int w = 80;
	public static final int h = 80;


	public static final int IncBudget = 50;
	public static final int BaseBudget = 100;
	public static final int BossIncBudget = 20;
	public static final int BossBaseBudget = 40;
	public static final int waveTransition = 5000;
	public static final int waveTimeLimit = 30000;
	public static final float weaponDrop = 0.01f, bossWeaponDrop = 0.9f,bossConsoDrop = 0.1f;
	public static final float consoPerCycle = 2;

	public static Array<String> weapons = new Array<String>();
	public static Array<String> conso = new Array<String>();

	public static void load() {
		weapons.add(DualGun.class.getName());
		weapons.add(SMG.class.getName());
		weapons.add(MiniGun.class.getName());
		weapons.add(FlameThrower.class.getName());
		weapons.add(Laser.class.getName());
		weapons.add(RocketLauncher.class.getName());
		weapons.add(Shotgun.class.getName());
		
		conso.add(TurretKit.class.getName());
		conso.add(Pheromon.class.getName());
		conso.add(Revive.class.getName());
		conso.add(Barricade.class.getName());
		conso.add(MineLauncher.class.getName());
	}
}
