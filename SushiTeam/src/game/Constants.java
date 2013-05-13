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
	public static int screenw = 1200;
	public static int screenh = 1000;
	public static int w = screenw/10;
	public static int h = screenh/10;

	public static int worldw = 80;
	public static int worldh = 80;
	public static int wallSize = 4;

	


	public static final int IncBudget = 50;
	public static final int BaseBudget = 100;
	public static final int BossIncBudget = 20;
	public static final int BossBaseBudget = 40;
	public static final int waveTransition = 5000;
	public static final int waveTimeLimit = 45000;
	public static final float weaponDrop = 0.01f, bossWeaponDrop = 0.9f,bossConsoDrop = 0.1f;
	public static final float consoPerCycle = 2;

	public static Array<String> weapons = new Array<String>();

	public static Array<Array<String>> weaponsTiers = new Array<Array<String>>();
	public static Array<String> conso = new Array<String>();

	public static void load() {
		Array<String> t1 = new Array<String>();
		Array<String> t2 = new Array<String>();
		Array<String> t3 = new Array<String>();
		weaponsTiers.add(t1);
		weaponsTiers.add(t2);
		weaponsTiers.add(t3);
		t1.add(DualGun.class.getName());
		t2.add(SMG.class.getName());
		t3.add(MiniGun.class.getName());
		t2.add(FlameThrower.class.getName());
		t3.add(Laser.class.getName());
		t3.add(RocketLauncher.class.getName());
		t2.add(Shotgun.class.getName());

		weapons.addAll(t1);
		weapons.addAll(t2);
		weapons.addAll(t3);

		conso.add(TurretKit.class.getName());
		conso.add(Pheromon.class.getName());
		conso.add(Revive.class.getName());
		conso.add(Barricade.class.getName());
		conso.add(MineLauncher.class.getName());
	}
}
