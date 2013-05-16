package game;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class Constants {

	public enum Drop {Ammo,Conso,Turret,Weapon};
	public enum ConsoDrop{TurretKit, Pheromon, Revive, Barricade, MineLauncher};
	public enum WeaponDrop{DualGun,SMG, MiniGun, FlameThrower, Laser, RocketLauncher, Shotgun};
	public enum MobDrop{Mob, Boss};
	
	public static final Vector2 heroSize = new Vector2(1.3f,2.0f);
	public static final Vector2 mobSize = new Vector2(1.3f,2.0f);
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

	public static Array<WeaponDrop> weapons = new Array<WeaponDrop>();
	public static Array<Array<WeaponDrop>> weaponsTiers = new Array<Array<WeaponDrop>>();

	public static void load() {
		Array<WeaponDrop> t1 = new Array<WeaponDrop>();
		Array<WeaponDrop> t2 = new Array<WeaponDrop>();
		Array<WeaponDrop> t3 = new Array<WeaponDrop>();
		weaponsTiers.add(t1);
		weaponsTiers.add(t2);
		weaponsTiers.add(t3);
		t1.add(WeaponDrop.DualGun);
		t2.add(WeaponDrop.SMG);
		t3.add(WeaponDrop.MiniGun);
		t2.add(WeaponDrop.FlameThrower);
		t3.add(WeaponDrop.Laser);
		t3.add(WeaponDrop.RocketLauncher);
		t2.add(WeaponDrop.Shotgun);

		weapons.addAll(t1);
		weapons.addAll(t2);
		weapons.addAll(t3);
	}
}
