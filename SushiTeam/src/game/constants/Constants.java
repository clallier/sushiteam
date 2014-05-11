package game.constants;

import java.util.EnumSet;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;

public class Constants {

	public enum LightColor {
		medium 		(.1f, .0f, .2f, .8f),
		fortress 	(.4f, .0f, .4f, .4f),
		fortressDark(.1f, .0f, .1f, 1.f),
		desert  	(.7f, .6f, .5f, 1.f),
		snow 		(.5f, .5f, .6f, .6f),
		moon 		(.1f, .0f, .4f, .1f),
		// object emitted color
		hero		(1.f, .9f, .15f, .7f),
		kraken		(1.f, .5f, .65f, .7f),
		cryotube	(1.f, .9f, .15f, .7f),
		black		(0f, 0f, .0f, .0f);
		
		private final Color color;
		
		LightColor (Float  r, Float g, Float b, Float intensity) {
			this.color = new Color(r, g, b, intensity);
		}
		
		public Color color() {
			return this.color;
		}

		// return color as Vector3
		public Vector3 v3() {
			return new Vector3(color.r, color.g, color.b);
		}
		
		// return intensity (0 = lo-power, 1 = hi-power) 
		public Float i() {
			return this.color.a;
		}

	
	}
	
	public enum Environment {desert, fortress, snow, moon};
	public enum Block {None, Wall, Water, Barricade, SpawnPoint, DropZone, OutDoor, InDoor, Cryotube, NoredCore, NoredNode, NoredTerminal, NoredLauncher, TriggerPoint, Tunnel};
	
	public enum DropType {
		none, ammo, conso, life, revive, stim, overdrive, weapon, 
		DualGun, SMG, MiniGun, FlameThrower, Laser, RocketLauncher, Shotgun, 
		TurretKit, Pheromon, Barricade, MineLauncher, Gun;
		
		public static EnumSet<DropType> WeaponDrop = EnumSet.range(DropType.DualGun, DropType.Shotgun);
		public static EnumSet<DropType> ConsoDrop = EnumSet.range(DropType.TurretKit, DropType.MineLauncher);
	}
	
	public enum MobType{leader, leek, leekHaste, tomato, potatoe, mushroom, boss, kraken}
	public enum WaveType {empty, BomberWave, HordeWave, SpitterWave, SplatcherWave, HasteWave, MasherWave, RallyWave, BossWave, Kraken}
	public enum HeroIdentity{NickySutter, NatachaPowers, JackFisher, SamFurry};
	/**
	 * 
	 */
	public enum CollideType {
				light		((short)0x0001), 
				ally		((short)0x0002),
				enemyHit	((short)0x0004),
				enemyPath 	((short)0x0008),
				block		((short)0x0010),
				bullet		((short)0x0020),
				enemyBullet	((short)0x0040),
				collectable ((short)0x0080),
				explosives  ((short)0x0100);

				private final short val;
				
				CollideType(short i) {
					this.val = i;
				}
				public short v() {
					return this.val;
				}
			};
	
	public enum Condition{DefaultWaveCondition, NoredDeathCondition, PlayerActiveCondition, CryotubeCondition, KrakenDeathCondition};
			
	public static Integer lightRays = 32; // 32 for android, 256 for desktop
	public static final Vector2 heroSize = new Vector2(0.5f,1.0f); //Values must be equals to pixelsize/basescale/scalefactor to match texture
	public static final Vector2 mobSize = new Vector2(1.1f,2.3f);
	public static final Vector2 masherSize = new Vector2(1.1f,2.3f);

	public static final Vector2 mushSize = new Vector2(1.1f,1.5f);
	public static final Vector2 splatcherSize = new Vector2(2f,2f);
	public static final Vector2 masherrSize = new Vector2(1.1f,2.3f);
	public static final Vector2 boxSize = new Vector2(0.8f,0.8f);
	public static final Vector2 bossSize =  new Vector2(1.2f,3f);

	// version
	public static final String version = "1.2";

	public static final int waveCycle = 5; 
	public static final int chainReleaseTime = 3000; //in ms 
	public static final float chainBonus = 0.22f; // in %
	public static final float maxChain = 50;
	public static final int IncBudget = 50;
	public static final int BaseBudget =  10;
	public static final int BossIncBudget = 25;
	public static final int BossBaseBudget = 1;
	public static final int waveTransition = 5000;
	public static final int waveTimeLimit = 45000;
	public static final float weaponDrop = 0.01f, bossWeaponDrop = 0.9f,bossConsoDrop = 0.1f;
	public static final float consoPerCycle = 4;
	public static float cryoTubeHP = 80;
	
	public static int nbPlayer = 1;
	//Should be false	
	public static final boolean cheatEnabled = true;
	public static final boolean ScoreDebug = false;
	
	//Should be true
	public static final boolean showGUIScreen = false;
	public static final boolean wavesActive = true;
	
	public static final int healbox = 2;
	public static final float textProba = 0.2f;
	public static float stimTimer = 10000;
	
	//Hard mode game constants
	public static final float HeroHp = 15;
	//Gunac
	public static final float HGunRange = 25000;
	public static final float HGunPower = 60;
	//Dual
	public static final float HDGunRange = 20000;
	public static final float HDGunPower = 60;
	//Smg
	public static final float HSMGRange = 14000;
	public static final float HSMGPower = 60;
	//gun
	public static final float HShotgRange = 20000;
	public static final float HShotgPower = 50;
	//FT
	public static final float HFthrowerRange = 7500;
	public static final float HFthrowerPower = 35;
	//minigun
	public static final float HMinigunRange = 20000;
	public static final float HMinigunPower = 65;
	public static final float FireSlowFactor = 0.8f;
	public static final float rangeScale = 1.5f;
	public static final float powerScale = 1.4f;
	
	public static final int smgAmmo = 90;
	public static final int minigunAmmo = 160;
	public static final int dualgunAmmo = 70;
	public static final int shellAmmo = 40;
	public static final int oilAmmo = 250;
	public static final int rocketAmmo = 20;
	public static final int laserAmmo = 400;
	
	public static final float rate = 1f;
	public static final float HasteAuraSpeed = 1.5f;
	public static final float acidDammage = 0.5f;
	public static final float leaderHP = 4;
	public static final float mobHP = 1;
	public static final float spitterHP = 2;
	public static final float bombersHP = 3f;
	public static final float masherHP = 2;
	public static final float FogSlow = 0.65f;
	public static final float mobSpeed = 8;
	public static final float noredCoreHP = 40;
	public static final float noredNodeHP = 8;
	public static final float noredLaucherHP = 20;
	public static final float noredTerminalHP = 20;
	
	public static final String leaderBoardServer = "http://qilinboard.appspot.com/scoreboard";
	public static final String leaderBoardNameDesktop= "lonestars-kong";
	public static final String leaderBoardNameMobile = "lonestars-mobile";
	
	public static Array<DropType> weapons = new Array<DropType>();
	public static Array<DropType> consumables = new Array<DropType>();
	public static Array<Array<DropType>> weaponsTiers = new Array<Array<DropType>>();
	public static Array<String> texts = new Array<String>();
	public static Array<String> bossTexts = new Array<String>();


	public static float dammageKick = 2.5f;
	public static float dammageSlowFactor = 0.0f;
	public static float mobAcc = 6000;

	public static final float screenTTL = 10000; //in ms

	/*Ads const*/
	public static final String adBanner = "410995621";
	public static final String adWall = "516489865";
	
	public static void load() {
		Array<DropType> t1 = new Array<DropType>();
		Array<DropType> t2 = new Array<DropType>();
		Array<DropType> t3 = new Array<DropType>();
		weaponsTiers.add(t1);
		weaponsTiers.add(t2);
		weaponsTiers.add(t3);
		t1.add(DropType.Gun);
		t1.add(DropType.DualGun);
		t1.add(DropType.SMG);
		
		t2.add(DropType.FlameThrower);
		t2.add(DropType.Shotgun);
		t3.add(DropType.MiniGun);
		t3.add(DropType.Laser);
		t3.add(DropType.RocketLauncher);

		weapons.addAll(t1);
		weapons.addAll(t2);
		weapons.addAll(t3);
		
		consumables.add(DropType.revive);
		consumables.add(DropType.TurretKit);
		consumables.add(DropType.Pheromon);
		consumables.add(DropType.Barricade);
		consumables.add(DropType.MineLauncher);
		
		texts.add("Arrrgh!");
		texts.add("Meow");
		texts.add("Leeeeaaaaaaak");
		
		bossTexts.add("Mecha-rot operational");
		bossTexts.add("Sensor calibrated");
		bossTexts.add("Brrrr Zing");
		bossTexts.add("bip... bip... bip...");
	}	
}
