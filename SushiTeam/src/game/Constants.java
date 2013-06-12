package game;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class Constants {

	public enum Drop {Ammo,Conso,Turret,Weapon, revive, life};
	public enum ConsoDrop{TurretKit, Pheromon, Barricade, MineLauncher};
	public enum WeaponDrop{DualGun,SMG, MiniGun, FlameThrower, Laser, RocketLauncher, Shotgun};
	public enum MobType{Mob, Boss}
	public enum HeroIdentity{NickySutter, NatachaPowers, JackFisher, SamFurry};
	public enum lang{en,fr};
	public static lang language = lang.en;
	
	public static final float bodyScale = 10;
	public static final float GUIIconSize = 32;

	public static final Vector2 heroSize = new Vector2(0.5f,1.0f); //Values must be equals to pixelsize/basescale/scalefactor to match texture
	public static final Vector2 mobSize = new Vector2(1.1f,2.3f);
	public static final Vector2 masherSize = new Vector2(1.1f,2.3f);

	public static final Vector2 mushSize = new Vector2(1.1f,1.5f);
	public static final Vector2 splatcherSize = new Vector2(2f,2f);
	public static final Vector2 masherrSize = new Vector2(1.1f,2.3f);
	public static final Vector2 boxSize = new Vector2(0.8f,0.8f);
	public static final Vector2 buildinSize = new Vector2(1.6f,1.6f);
	public static final Vector2 bossSize =  new Vector2(1.2f,3f);

	// version
	public static final String version = "1.2";
	/*Graphics*/
	public static int screenw = 700;
	public static int screenh = 600;
	public static int menuH = 40;
	public static float viewportw = 1000f;
	public static float viewporth = 1000;
	public static int w = (int) (screenw/bodyScale);
	public static int h = (int) (screenh/bodyScale);

	public static float worldh = 40;
	public static float worldw = 50f;
	
	public static final int waveCycle = 5; 
	public static final int chainReleaseTime = 3000; //in ms 
	public static final float chainBonus = 0.22f; // in %
	public static final float maxChain = 50;
	public static final int IncBudget = 50;
	public static final int BaseBudget =  100;
	public static final int BossIncBudget = 25;
	public static final int BossBaseBudget = 1;
	public static final int waveTransition = 5000;
	public static final int waveTimeLimit = 45000;
	public static final float weaponDrop = 0.01f, bossWeaponDrop = 0.9f,bossConsoDrop = 0.1f;
	public static final float consoPerCycle = 4;
	public static final float heroHp = 10;

	public static final String texturesPath = "texture";	
	public static final String font = "data/font/default.fnt";
	
	//Should be false	
	public static boolean box2DDebug = true;
	public static final boolean cheatEnabled = true;
	public static final boolean simulation = false;
	public static final boolean ScoreDebug = false;
	public static final boolean bossDebug =  false;
	public static final boolean mobDebug = false;
	public static final boolean fullScreenDebug = true;
	public static final boolean texturePackingDebug = false;

	//Should be true
	public static final boolean showGUIScreen = false;
	public static final boolean wavesActive = false;

	
	public static final float mobDrop = 1/8f;
	
	public static final int healbox = 1;
	public static final float textProba = 0.2f;
	public static float stimTimer = 10000;
	
	//Hard mode game constants
	public static boolean hard = true;

	public static final float HHp = 15;
	//Gunac
	public static final float HGunRange = 7000;
	public static final float HGunPower = 40;
	//Dual
	public static final float HDGunRange = 8000;
	public static final float HDGunPower = 40;
	//Smg
	public static final float HSMGRange = 10000;
	public static final float HSMGPower = 40;
	//shotgun
	public static final float HShotgRange = 6000;
	public static final float HShotgPower = 60;
	//FT
	public static final float HFthrowerRange = 5000;
	public static final float HFthrowerPower = 15;
	//minigun
	public static final float HMinigunRange = 10000;
	public static final float HMinigunPower = 20;
	public static final float FireSlowFactor = 0.8f;
	public static final float rangeScale = 1.5f;
	public static final float powerScale = 1.4f;
	
	public static final int smgAmmo = 90;
	public static final int minigunAmmo = 160;
	public static final int dualgunAmmo = 70;
	public static final int shellAmmo = 40;
	public static final int oilAmmo = 250;
	public static final int rocketAmmo = 20;
	public static final int laserAmmo = 600;
	
	public static final float rate = 1f;
	public static final float HasteAuraSpeed = 1.5f;
	public static final float acidDammage = 0.5f;
	public static final float leaderHP = 5;
	public static final float mobHP = 1;
	public static final float spitterHP = 2;
	public static final float bombersHP = 3f;
	public static final float masherHP = 2;
	public static final float FogSlow = 0.65f;
	public static final float mobSpeed = 8;
	
	//Waves ,
	public static final int bomberWave = 9;
	public static final int hordeWave = 11;
	
	public static final float bomberBudget = 8;
	public static final float hordeBudget = 5;
	public static final float leaderBudget = 100;
	public static final float mobBudget = 10;
	
	public static final String leaderBoardServer = "http://qilinboard.appspot.com/scoreboard";
	public static final String leaderBoardName = "lonestars-kong";
	//*
	public static int SpitterWave = 4;
	public static int SplatcherWave = 8;
	public static int HasteWave = 16;
	public static int MasherWave = 13;
	public static int RallyWave = 17;
	/*/
	public static int SpitterWave = 0;
	public static int SplatcherWave = 0;
	public static int HasteWave = 0;
	public static int MasherWave = 0;
	public static int RallyWave = 0;
	//*/
	public static Array<WeaponDrop> weapons = new Array<WeaponDrop>();
	public static Array<Array<WeaponDrop>> weaponsTiers = new Array<Array<WeaponDrop>>();
	public static Array<String> texts = new Array<String>();
	public static Array<String> bossTexts = new Array<String>();
	public static CharSequence anyKeyText = "Press any key on\nKeyboard, numpad or Gamepad";


	public static void load() {
		Array<WeaponDrop> t1 = new Array<WeaponDrop>();
		Array<WeaponDrop> t2 = new Array<WeaponDrop>();
		Array<WeaponDrop> t3 = new Array<WeaponDrop>();
		weaponsTiers.add(t1);
		weaponsTiers.add(t2);
		weaponsTiers.add(t3);
		t1.add(WeaponDrop.DualGun);
		t1.add(WeaponDrop.SMG);
		
		t2.add(WeaponDrop.FlameThrower);
		t2.add(WeaponDrop.Shotgun);
		t3.add(WeaponDrop.MiniGun);
		t3.add(WeaponDrop.Laser);
		t3.add(WeaponDrop.RocketLauncher);

		weapons.addAll(t1);
		weapons.addAll(t2);
		weapons.addAll(t3);
		
		texts.add("Arrrgh!");
		texts.add("Meow");
		texts.add("Leeeeaaaaaaak");
		
		bossTexts.add("Mecha-rot operational");
		bossTexts.add("Sensor calibrated");
		bossTexts.add("Brrrr Zing");
		bossTexts.add("bip... bip... bip...");
	}
	
	/*Weapon const*/
	
	
	
}
