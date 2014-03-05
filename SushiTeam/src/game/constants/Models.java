package game.constants;

import com.badlogic.gdx.math.Vector2;

import engine.Assets;
import engine.SimulationRenderer.Layer;
import engine.render.HotPoint;
import engine.render.OrientedAnim;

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

	public static OrientedAnim leader;
	public static OrientedAnim leaderStop;
	public static OrientedAnim leaderBash;
	
	public static OrientedAnim mine;
	public static OrientedAnim shadow;
	public static OrientedAnim shadowbig;
	public static OrientedAnim karmaBlue;
	public static OrientedAnim karmaRed;
	public static OrientedAnim bulletCrate, laserCrate, oilCrate, rocketCrate, shellCrate;
	public static OrientedAnim gunCrate, flameThrowerCrate, rifleCrate, 
	minigunCrate, launcherCrate, shotgunCrate, smgCrate, barricadeCrate, 
	mineCrate, pheromonCrate, defibCrate, turretkitCrate, lifeCrate, quadCrate, speedCrate;
	
	public static OrientedAnim boss;
	public static OrientedAnim bossStop;
	public static OrientedAnim noredCore;
	public static OrientedAnim noredTerminal;
	public static OrientedAnim noredNode;
	public static OrientedAnim noredLauncher;
	public static OrientedAnim noredTerminalOff;
	public static OrientedAnim noredNodeOff;
	public static OrientedAnim noredLauncherOff;
	
	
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
	
	public static OrientedAnim turret;
	public static OrientedAnim doorOpened, doorClosed, doorOpening, doorClosing;
	public static OrientedAnim jeep;
	public static OrientedAnim cryoTube;
	
	public static OrientedAnim water1, water2, water3, water4, water5, water6, water7, water8, water9;
	public static OrientedAnim kraken;
	
	public static void load(Assets a){
		Vector2 E, W, N, S;
			
		mine = new OrientedAnim( Anims.mine );
		shadow = new OrientedAnim( Anims.shadow );
		shadowbig = new OrientedAnim( Anims.shadowbig );
		karmaBlue = new OrientedAnim( Anims.karmaBlue );
		karmaRed = new OrientedAnim( Anims.karmaRed );
		bulletCrate = new OrientedAnim(Anims.bulletCrate); 
		laserCrate = new OrientedAnim(Anims.laserCrate);
		oilCrate = new OrientedAnim(Anims.oilCrate);
		rocketCrate = new OrientedAnim(Anims.rocketCrate);
		shellCrate = new OrientedAnim(Anims.shellCrate);
		gunCrate = new OrientedAnim(Anims.gunCrate);
		flameThrowerCrate = new OrientedAnim(Anims.flameThrowerCrate);
		rifleCrate = new OrientedAnim(Anims.rifleCrate);
		minigunCrate = new OrientedAnim(Anims.minigunCrate);
		launcherCrate = new OrientedAnim(Anims.launcherCrate);
		shotgunCrate = new OrientedAnim(Anims.shotgunCrate);
		smgCrate = new OrientedAnim(Anims.smgCrate);
		barricadeCrate = new OrientedAnim(Anims.barricadeCrate);
		mineCrate = new OrientedAnim(Anims.mineCrate);
		pheromonCrate = new OrientedAnim(Anims.pheromonCrate);
		defibCrate = new OrientedAnim(Anims.defibCrate);
		turretkitCrate = new OrientedAnim(Anims.turretkitCrate);
		lifeCrate = new OrientedAnim(Anims.lifeCrate);
		quadCrate = new OrientedAnim(Anims.quadCrate); 
		speedCrate  = new OrientedAnim(Anims.speedCrate);

		DragonNinja = new OrientedAnim(Anims.NickySutterB, Anims.NickySutterF,
				Anims.NickySutterR, Anims.NickySutterL);
		DragonNinjaStop = new OrientedAnim(Anims.NickySutterBStop,
				Anims.NickySutterFStop, Anims.NickySutterRStop,
				Anims.NickySutterLStop);
		WinterShield = new OrientedAnim(Anims.NatachaPowersB,
				Anims.NatachaPowersF, Anims.NatachaPowersR,
				Anims.NatachaPowersL);
		WinterShieldStop = new OrientedAnim(Anims.NatachaPowersBStop,
				Anims.NatachaPowersFStop, Anims.NatachaPowersRStop,
				Anims.NatachaPowersLStop);
		BlackRonin = new OrientedAnim(Anims.JackFisherB, Anims.JackFisherF,
				Anims.JackFisherR, Anims.JackFisherL);
		BlackRoninStop = new OrientedAnim(Anims.JackFisherBStop,
				Anims.JackFisherFStop, Anims.JackFisherRStop,
				Anims.JackFisherLStop);
		TheFurry = new OrientedAnim(Anims.SamFurryB, Anims.SamFurryF,
				Anims.SamFurryR, Anims.SamFurryL);
		TheFurryStop = new OrientedAnim(Anims.SamFurryBStop,
				Anims.SamFurryFStop, Anims.SamFurryRStop, Anims.SamFurryLStop);

		boss = new OrientedAnim( Anims.bossR,  Anims.bossL, Anims.bossR,  Anims.bossL); 
		bossStop = new OrientedAnim( Anims.bossRStop,  Anims.bossLStop, Anims.bossRStop,  Anims.bossLStop); 

		noredCore = new OrientedAnim(Anims.noredCore);
		noredTerminal = new OrientedAnim(Anims.noredTerminal);
		noredNode = new OrientedAnim(Anims.noredNode);
		noredLauncher = new OrientedAnim(Anims.noredLauncher);
		
		noredTerminalOff = new OrientedAnim(Anims.noredTerminalOff);
		noredNodeOff = new OrientedAnim(Anims.noredNodeOff);
		noredLauncherOff = new OrientedAnim(Anims.noredLauncherOff);
		
		mob = new OrientedAnim( Anims.mobR,  Anims.mobL, Anims.mobR,  Anims.mobL);
		mobBash = new OrientedAnim(Anims.mobRAttack,Anims.mobLAttack,Anims.mobRAttack,Anims.mobLAttack);
		mobStop = new OrientedAnim(Anims.mobRStop, Anims.mobLStop, Anims.mobRStop, Anims.mobLStop);
		
		leader = new OrientedAnim( Anims.leaderR,  Anims.leaderL, Anims.leaderR,  Anims.leaderL);
		leaderBash = new OrientedAnim(Anims.leaderRAttack,Anims.leaderLAttack,Anims.leaderRAttack,Anims.leaderLAttack);
		leaderStop = new OrientedAnim(Anims.leaderRStop, Anims.leaderLStop, Anims.leaderRStop, Anims.leaderLStop);
		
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
		leader.addMod(			"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		leaderBash.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		leaderStop.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		mush.addMod(			"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		mushBash.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		mushStop.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		masher.addMod(			"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		masherBash.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		masherStop.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		Splatcher.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		SplatcherBash.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		SplatcherStop.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		
		E = S = N = W = new Vector2(-5,-5);
		bulletCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //bulletCrate); 
		laserCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //laserCrate);
		oilCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //oilCrate);
		rocketCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //rocketCrate);
		shellCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //shellCrate);
		gunCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //gunCrate);
		flameThrowerCrate.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //flameThrowerCrate);
		rifleCrate.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //instagibCrate);
		minigunCrate.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //minigunCrate);
		launcherCrate.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //launcherCrate);
		shotgunCrate.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //shotgunCrate);
		smgCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //smgCrate);
		barricadeCrate.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //barricadeCrate);
		mineCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //mineCrate);
		pheromonCrate.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //pheromonCrate);
		defibCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //defibCrate);
		turretkitCrate.addMod(	"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //turretkitCrate);
		lifeCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //lifeCrate);
		quadCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //quadCrate); 
		speedCrate.addMod(		"shadow", new HotPoint(N,S,E,W, Layer.ActorBG));  //speedCrate);
		
		// aura
		E = new Vector2(-55,-37.5f);
		W = new Vector2(-55,-37.5f);
		N = new Vector2(-55,-37.5f);
		S = new Vector2(-55,-37.5f);
		mob.addMod(				"karma", new HotPoint(N,S,E,W, Layer.ActorBG));
		mobBash.addMod(			"karma", new HotPoint(N,S,E,W, Layer.ActorBG));
		mobStop.addMod(			"karma", new HotPoint(N,S,E,W, Layer.ActorBG));
		
		masher.addMod(				"karma", new HotPoint(N,S,E,W, Layer.ActorBG));
		masher.addMod(			"karma", new HotPoint(N,S,E,W, Layer.ActorBG));
		masher.addMod(			"karma", new HotPoint(N,S,E,W, Layer.ActorBG));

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
		DragonNinja.addMod("shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		DragonNinjaStop.addMod("shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		WinterShield.addMod("shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		WinterShieldStop.addMod("shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		BlackRonin.addMod("shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		BlackRoninStop.addMod("shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		TheFurry.addMod("shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		TheFurryStop.addMod("shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		
		//turret
		E = S = N = W = new Vector2(-5,-4);
		turret = new OrientedAnim(Anims.turretB, Anims.turretF, Anims.turretR, Anims.turretL);
		turret.addMod("shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		
		//doors
		E = S = N = W = new Vector2(0, 0);
		doorOpened = new OrientedAnim(Anims.doorOpened);
		doorClosed = new OrientedAnim(Anims.doorClosed);
		doorOpening = new OrientedAnim(Anims.doorOpening);
		doorClosing = new OrientedAnim(Anims.doorClosing);
		
		// jeep
		jeep = new OrientedAnim(Anims.jeep);
		
		//cryoTube
		E = S = N = W = new Vector2(-5,-5);
		cryoTube = new OrientedAnim(Anims.cryoTube);
		cryoTube.addMod("shadow", new HotPoint(N,S,E,W, Layer.ActorBG));
		
		// wateranim
		water1 = new OrientedAnim(Anims.water1);
		water2 = new OrientedAnim(Anims.water2);
		water3 = new OrientedAnim(Anims.water3);
		water4 = new OrientedAnim(Anims.water4);
		water5 = new OrientedAnim(Anims.water5);
		water6 = new OrientedAnim(Anims.water6);
		water7 = new OrientedAnim(Anims.water7);
		water8 = new OrientedAnim(Anims.water8);
		water9 = new OrientedAnim(Anims.water9);
		
		// kraken
		kraken = new OrientedAnim(Anims.kraken);
	}

	public static OrientedAnim getWaterAnim(int type) {
		if(type == 1) return water1;
		else if(type == 2) return water2;
		else if(type == 3) return water3;
		else if(type == 4) return water4;
		else if(type == 6) return water6;
		else if(type == 7) return water7;
		else if(type == 8) return water8;
		else if(type == 9) return water9;
		else return water5;
			
	}

}
