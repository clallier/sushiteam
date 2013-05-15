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
import game.behavior.weapon.Weapon;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class Constants {
	public static final Vector2 heroSize = new Vector2(1.3f,2.0f);
	public static final Vector2 boxSize = new Vector2(2f,2f);
	public static final Vector2 buildinSize = new Vector2(1.6f,1.6f);

	// scales
	public static final Vector2 baseScale = new Vector2(2f,2f);

	/*Graphics*/
	public static int screenw = 800;
	public static int screenh = 800;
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

	public static Array<Weapon> weapons = new Array<Weapon>();

	public static Array<Array<Weapon>> weaponsTiers = new Array<Array<Weapon>>();
	public static Array<Weapon> conso = new Array<Weapon>();

	public static void load() {
		Array<Weapon> t1 = new Array<Weapon>();
		Array<Weapon> t2 = new Array<Weapon>();
		Array<Weapon> t3 = new Array<Weapon>();
		weaponsTiers.add(t1);
		weaponsTiers.add(t2);
		weaponsTiers.add(t3);
		t1.add(new DualGun());
		t2.add(new SMG());
		t3.add(new MiniGun());
		t2.add(new FlameThrower());
		t3.add(new Laser());
		t3.add(new RocketLauncher());
		t2.add(new Shotgun());

		weapons.addAll(t1);
		weapons.addAll(t2);
		weapons.addAll(t3);

		conso.add(new TurretKit());
		conso.add(new Pheromon());
		conso.add(new Revive());
		conso.add(new Barricade());
		conso.add(new MineLauncher());
	}
}
