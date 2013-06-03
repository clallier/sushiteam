package game;

import com.badlogic.gdx.math.Vector2;

import engine.Assets;
import engine.HotPoint;
import engine.OrientedAnim;
import engine.SimulationRenderer.Layer;

public class Models {

	public static OrientedAnim DragonNinja, WinterShield, BlackRonin, TheFurry;
	public static OrientedAnim DragonNinjaStop, WinterShieldStop, BlackRoninStop, TheFurryStop;

	public static OrientedAnim gun;
	public static OrientedAnim smg;
	public static OrientedAnim shotgun ;
	public static OrientedAnim rocketLauncher;
	public static OrientedAnim flameThrower ;
	public static OrientedAnim minigun ;
	public static OrientedAnim dualgun;
	public static OrientedAnim laserRiffle;
	
	
	public static OrientedAnim mob;
	public static OrientedAnim mobStop;
	public static OrientedAnim mobBash;

	public static OrientedAnim mine;
	public static OrientedAnim shadow;
	public static OrientedAnim karmaBlue;
	public static OrientedAnim karmaRed;
	
	public static OrientedAnim boss;
	public static OrientedAnim bossStop;
	
	public static OrientedAnim mush;
	public static OrientedAnim mushStop;
	public static OrientedAnim mushBash;
	
	public static OrientedAnim masher;
	public static OrientedAnim masherStop;
	public static OrientedAnim masherBash;
	
	public static OrientedAnim Splatcher;
	public static OrientedAnim SplatcherStop;
	public static OrientedAnim SplatcherBash;
	public static OrientedAnim acidPuddle;

	public static void load(Assets a){
		Vector2 E, W, N, S;
		
		mine = new OrientedAnim( Anims.mine, Anims.mine, Anims.mine, Anims.mine);
		shadow = new OrientedAnim( Anims.shadow, Anims.shadow, Anims.shadow, Anims.shadow);
		karmaBlue = new OrientedAnim( Anims.karmaBlue, Anims.karmaBlue, Anims.karmaBlue, Anims.karmaBlue);
		karmaRed = new OrientedAnim( Anims.karmaRed, Anims.karmaRed, Anims.karmaRed, Anims.karmaRed);

		DragonNinja = new OrientedAnim( 		Anims.NickySutterB,  		Anims.NickySutterF, 		Anims.NickySutterR,  		Anims.NickySutterL);
		DragonNinjaStop = new OrientedAnim( 	Anims.NickySutterBStop,  	Anims.NickySutterFStop, 	Anims.NickySutterRStop,  	Anims.NickySutterLStop);
		WinterShield = new OrientedAnim( 		Anims.NatachaPowersB,  		Anims.NatachaPowersF, 		Anims.NatachaPowersR,  		Anims.NatachaPowersL);  
		WinterShieldStop = new OrientedAnim( 	Anims.NatachaPowersBStop,  	Anims.NatachaPowersFStop, 	Anims.NatachaPowersRStop,  	Anims.NatachaPowersLStop);
		BlackRonin = new OrientedAnim( 			Anims.JackFisherB,  		Anims.JackFisherF, 			Anims.JackFisherR,  		Anims.JackFisherL);  
		BlackRoninStop = new OrientedAnim( 		Anims.JackFisherBStop,  	Anims.JackFisherFStop, 		Anims.JackFisherRStop,  	Anims.JackFisherLStop);
		TheFurry = new OrientedAnim( 			Anims.SamFurryB,  			Anims.SamFurryF, 			Anims.SamFurryR,  			Anims.SamFurryL);  
		TheFurryStop = new OrientedAnim( 		Anims.SamFurryBStop,  		Anims.SamFurryFStop, 		Anims.SamFurryRStop,  		Anims.SamFurryLStop);


		boss = new OrientedAnim( Anims.bossR,  Anims.bossL, Anims.bossR,  Anims.bossL); 
		bossStop = new OrientedAnim( Anims.bossRStop,  Anims.bossLStop, Anims.bossRStop,  Anims.bossLStop); 

		mob = new OrientedAnim( Anims.mobR,  Anims.mobL, Anims.mobR,  Anims.mobL);
		mobBash = new OrientedAnim(Anims.mobRAttack,Anims.mobLAttack,Anims.mobRAttack,Anims.mobLAttack);
		mobStop = new OrientedAnim(Anims.mobRStop, Anims.mobLStop, Anims.mobRStop, Anims.mobLStop);
		
		mush = new OrientedAnim(Anims.mushhL,Anims.mushhL,Anims.mushhR,Anims.mushhL);
		mushStop = new OrientedAnim(Anims.mushhStopL,Anims.mushhStopR,Anims.mushhStopR,Anims.mushhStopL);
		mushBash = new OrientedAnim(Anims.mushhLAttack,Anims.mushhLAttack,Anims.mushhRAttack,Anims.mushhLAttack);
		
		masher = new OrientedAnim(Anims.masherL,Anims.masherL,Anims.masherR,Anims.masherL);
		masherStop = new OrientedAnim(Anims.masherStopL,Anims.masherStopR,Anims.masherStopR,Anims.masherStopL);
		masherBash = new OrientedAnim(Anims.masherLAttack,Anims.masherLAttack,Anims.masherRAttack,Anims.masherLAttack);

		Splatcher = new OrientedAnim(Anims.splattcherL,Anims.splattcherL,Anims.splattcherR,Anims.splattcherL);
		SplatcherStop = new OrientedAnim(Anims.splattcherStopL,Anims.splattcherStopR,Anims.splattcherStopR,Anims.splattcherStopL);
		SplatcherBash = new OrientedAnim(Anims.splattcherLAttack,Anims.splattcherLAttack,Anims.splattcherRAttack,Anims.splattcherLAttack);
		
		E = S = N = W = new Vector2(0,0);
		boss.addMod(			"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		bossStop.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		mob.addMod(				"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		mobBash.addMod(			"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		mobStop.addMod(			"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		mush.addMod(			"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		mushBash.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		mushStop.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		masher.addMod(			"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		masherBash.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		masherStop.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		Splatcher.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		SplatcherBash.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		SplatcherStop.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		
		// aura
		E = new Vector2(-55,-60);
		W = new Vector2(-55,-60);
		N = new Vector2(-55,-60);
		S = new Vector2(-55,-60);
		mob.addMod(				"karma", new HotPoint(N,S,E,W, Layer.ActorBG));
		mobBash.addMod(			"karma", new HotPoint(N,S,E,W, Layer.ActorBG));
		mobStop.addMod(			"karma", new HotPoint(N,S,E,W, Layer.ActorBG));
		
		
		// Weapons 
		E = new Vector2(-1,0);
		W = new Vector2(-1,0);
		N = new Vector2(-1,0);
		S = new Vector2(8,10);
		gun = new OrientedAnim(a,Textures.none,Textures.gunF,Textures.gun,Textures.gunL,new HotPoint(N,S,E,W));

		E = new Vector2(-3,2);
		W = new Vector2(4,2);
		N = new Vector2(0,0);
		S = new Vector2(9,11);
		smg = new OrientedAnim(a,Textures.none,Textures.smgF,Textures.smg,Textures.smgL,new HotPoint(N,S,E,W));
		
		E = new Vector2(-1,1);
		W = new Vector2(+8,+1);
		N = new Vector2(0,0);
		S = new Vector2(7,14);
		shotgun = new OrientedAnim(a,Textures.none,Textures.shotgunF,Textures.shotgun,Textures.shotgunL,new HotPoint(N,S,E,W));

		E = new Vector2(-2,2);
		W = new Vector2(+10,+1);
		N = new Vector2(0,0);
		S = new Vector2(8,12);
		rocketLauncher = new OrientedAnim(a,Textures.none,Textures.launcherF,Textures.launcher,Textures.launcherL,new HotPoint(N,S,E,W));

		E = new Vector2(+12,6);
		W = new Vector2(0,+6);
		N = new Vector2(-8,-13);
		S = new Vector2(8,15);
		flameThrower = new OrientedAnim(a,Textures.flameThrowerB,Textures.flameThrowerF,Textures.flameThrower,Textures.flameThrowerL,new HotPoint(N,S,E,W));

		E = new Vector2(0,6);
		W = new Vector2(+13,+6);
		N = new Vector2(0,0);
		S = new Vector2(8,17);
		minigun = new OrientedAnim(a,Textures.none,Textures.minigunF,Textures.minigun,Textures.minigunL,new HotPoint(N,S,E,W));

		E = new Vector2(-1,0);
		W = new Vector2(-1,+0);
		N = new Vector2(0,0);
		S = new Vector2(8,10);
		dualgun = new OrientedAnim(a,Textures.none,Textures.dualgunF,Textures.dualgun,Textures.dualgunL,new HotPoint(N,S,E,W));

		E = new Vector2(-2,-1);
		W = new Vector2(+8,-1);
		N = new Vector2(0,0);
		S = new Vector2(6,10);
		laserRiffle = new OrientedAnim(a,Textures.none,Textures.laserRifleF,Textures.laserRifle,Textures.laserRifleL,new HotPoint(N,S,E,W));

		E = new Vector2(18,19);
		W = new Vector2(-2,+19);
		N = new Vector2(0,0);
		S = new Vector2(18,20);
		
		acidPuddle = new OrientedAnim(Anims.acidePuddle,Anims.acidePuddle,Anims.acidePuddle,Anims.acidePuddle);
		
		DragonNinja.addMod("weapon", new HotPoint(N,S,E,W));
		DragonNinjaStop.addMod("weapon", new HotPoint(N,S,E,W));
		WinterShield.addMod("weapon", new HotPoint(N,S,E,W));
		WinterShieldStop.addMod("weapon", new HotPoint(N,S,E,W));
		BlackRonin.addMod("weapon", new HotPoint(N,S,E,W));
		BlackRoninStop.addMod("weapon", new HotPoint(N,S,E,W));
		TheFurry.addMod("weapon", new HotPoint(N,S,E,W));
		TheFurryStop.addMod("weapon", new HotPoint(N,S,E,W));
		
		E = S = N = W = new Vector2(0,0);
		DragonNinja.addMod("shadow", new HotPoint(N,S,E,W));
		DragonNinjaStop.addMod("shadow", new HotPoint(N,S,E,W));
		WinterShield.addMod("shadow", new HotPoint(N,S,E,W));
		WinterShieldStop.addMod("shadow", new HotPoint(N,S,E,W));
		BlackRonin.addMod("shadow", new HotPoint(N,S,E,W));
		BlackRoninStop.addMod("shadow", new HotPoint(N,S,E,W));
		TheFurry.addMod("shadow", new HotPoint(N,S,E,W));
		TheFurryStop.addMod("shadow", new HotPoint(N,S,E,W));
	}

}
