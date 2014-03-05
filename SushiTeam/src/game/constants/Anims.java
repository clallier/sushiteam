package game.constants;

import com.badlogic.gdx.utils.Array;

import engine.Assets;
import engine.render.Anim;

public class Anims {

	public static Anim turretL, turretR, turretF, turretB;
	
	public static Anim mobL, mobR, mobLAttack, mobRAttack;
	public static Anim mobLStop,mobRStop;

	public static Anim leaderL, leaderR, leaderLAttack, leaderRAttack;
	public static Anim leaderLStop,leaderRStop;

	public static Anim mushhL, mushhR, mushhLAttack, mushhRAttack;
	public static Anim mushhStopL, mushhStopR;

	public static Anim masherL, masherR, masherLAttack, masherRAttack;
	public static Anim masherStopL, masherStopR;

	public static Anim splattcherL, splattcherR, splattcherLAttack, splattcherRAttack;
	public static Anim splattcherStopL, splattcherStopR;

	public static Anim NickySutterR;
	public static Anim NickySutterL;
	public static Anim NickySutterF;
	public static Anim NickySutterB;
	
	public static Anim JackFisherR;
	public static Anim JackFisherL;
	public static Anim JackFisherF;
	public static Anim JackFisherB;
	
	public static Anim SamFurryR;
	public static Anim SamFurryL;
	public static Anim SamFurryF;
	public static Anim SamFurryB;
	
	public static Anim NatachaPowersR;
	public static Anim NatachaPowersL;
	public static Anim NatachaPowersF;
	public static Anim NatachaPowersB;
	
	public static Anim NickySutterRStop;
	public static Anim NickySutterLStop;
	public static Anim NickySutterFStop;
	public static Anim NickySutterBStop;
	
	public static Anim JackFisherRStop;
	public static Anim JackFisherLStop;
	public static Anim JackFisherFStop;
	public static Anim JackFisherBStop;
	
	public static Anim SamFurryRStop;
	public static Anim SamFurryLStop;
	public static Anim SamFurryFStop;
	public static Anim SamFurryBStop;
	
	public static Anim NatachaPowersRStop;
	public static Anim NatachaPowersLStop;
	public static Anim NatachaPowersFStop;
	public static Anim NatachaPowersBStop;
	
	
	public static Anim mine = null, shadow = null, shadowbig = null, karmaRed = null, karmaBlue = null;
	public static Anim bossR = null, bossL = null;
	public static Anim bossLStop;

	public static Anim bossRStop = null;
	public static Anim acidePuddle = null;
	public static Anim bulletCrate, laserCrate, oilCrate, rocketCrate, shellCrate;
	public static Anim gunCrate, flameThrowerCrate, rifleCrate, 
	minigunCrate, launcherCrate, shotgunCrate, smgCrate, barricadeCrate, 
	mineCrate, pheromonCrate, defibCrate, turretkitCrate, lifeCrate, quadCrate, speedCrate;
	
	public static Anim doorOpened = null, doorClosed = null, doorOpening = null, doorClosing = null;
	public static Anim jeep = null;
	public static Anim cryoTube = null;
	
	public static Anim noredCore;
	public static Anim noredTerminal;
	public static Anim noredNode;
	public static Anim noredLauncher;
	public static Anim noredTerminalOff;
	public static Anim noredNodeOff;
	public static Anim noredLauncherOff;
	
	public static Anim water1, water2, water3, water4, water5, water6, water7, water8, water9;
	public static Anim kraken;	
	
	public static int speed = 125;
	
	
	public static void load(Assets a){
		Array<String> array = new Array<String>();
		
		//NickySutter
		array.add(Textures.NickySutterR0);
		array.add(Textures.NickySutterR1);
		array.add(Textures.NickySutterR2);
		array.add(Textures.NickySutterR3);
		array.add(Textures.NickySutterR4);
		array.add(Textures.NickySutterR5);
		array.add(Textures.NickySutterR6);
		array.add(Textures.NickySutterR7);
		NickySutterR = new Anim(a, array, speed);
		array.clear();
		
		array.add(Textures.NickySutterL0);
		array.add(Textures.NickySutterL1);
		array.add(Textures.NickySutterL2);
		array.add(Textures.NickySutterL3);
		array.add(Textures.NickySutterL4);
		array.add(Textures.NickySutterL5);
		array.add(Textures.NickySutterL6);
		array.add(Textures.NickySutterL7);
		NickySutterL = new Anim(a, array, speed);
		array.clear();
		
		array.add(Textures.NickySutterF0);
		array.add(Textures.NickySutterF1);
		array.add(Textures.NickySutterF2);
		array.add(Textures.NickySutterF3);
		array.add(Textures.NickySutterF4);
		array.add(Textures.NickySutterF5);
		array.add(Textures.NickySutterF6);
		array.add(Textures.NickySutterF7);
		NickySutterF = new Anim(a, array, speed);
		array.clear();
		
		array.add(Textures.NickySutterB0);
		array.add(Textures.NickySutterB1);
		array.add(Textures.NickySutterB2);
		array.add(Textures.NickySutterB3);
		array.add(Textures.NickySutterB4);
		array.add(Textures.NickySutterB5);
		array.add(Textures.NickySutterB6);
		array.add(Textures.NickySutterB7);
		NickySutterB = new Anim(a, array, speed);
		array.clear();
		
		//JackFisher
		array.add(Textures.JackFisherR0);
		array.add(Textures.JackFisherR1);
		array.add(Textures.JackFisherR2);
		array.add(Textures.JackFisherR3);
		array.add(Textures.JackFisherR4);
		array.add(Textures.JackFisherR5);
		array.add(Textures.JackFisherR6);
		array.add(Textures.JackFisherR7);
		JackFisherR = new Anim(a, array, speed);
		array.clear();
		
		array.add(Textures.JackFisherL0);
		array.add(Textures.JackFisherL1);
		array.add(Textures.JackFisherL2);
		array.add(Textures.JackFisherL3);
		array.add(Textures.JackFisherL4);
		array.add(Textures.JackFisherL5);
		array.add(Textures.JackFisherL6);
		array.add(Textures.JackFisherL7);
		JackFisherL = new Anim(a, array, speed);
		array.clear();
		
		array.add(Textures.JackFisherF0);
		array.add(Textures.JackFisherF1);
		array.add(Textures.JackFisherF2);
		array.add(Textures.JackFisherF3);
		array.add(Textures.JackFisherF4);
		array.add(Textures.JackFisherF5);
		array.add(Textures.JackFisherF6);
		array.add(Textures.JackFisherF7);
		JackFisherF = new Anim(a, array, speed);
		array.clear();
		
		array.add(Textures.JackFisherB0);
		array.add(Textures.JackFisherB1);
		array.add(Textures.JackFisherB2);
		array.add(Textures.JackFisherB3);
		array.add(Textures.JackFisherB4);
		array.add(Textures.JackFisherB5);
		array.add(Textures.JackFisherB6);
		array.add(Textures.JackFisherB7);
		JackFisherB = new Anim(a, array, speed);
		array.clear();
		
		//SamFurry
		array.add(Textures.SamFurryR0);
		array.add(Textures.SamFurryR1);
		array.add(Textures.SamFurryR2);
		array.add(Textures.SamFurryR3);
		array.add(Textures.SamFurryR4);
		array.add(Textures.SamFurryR5);
		array.add(Textures.SamFurryR6);
		array.add(Textures.SamFurryR7);
		SamFurryR = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.SamFurryL0);
		array.add(Textures.SamFurryL1);
		array.add(Textures.SamFurryL2);
		array.add(Textures.SamFurryL3);
		array.add(Textures.SamFurryL4);
		array.add(Textures.SamFurryL5);
		array.add(Textures.SamFurryL6);
		array.add(Textures.SamFurryL7);
		SamFurryL = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.SamFurryF0);
		array.add(Textures.SamFurryF1);
		array.add(Textures.SamFurryF2);
		array.add(Textures.SamFurryF3);
		array.add(Textures.SamFurryF4);
		array.add(Textures.SamFurryF5);
		array.add(Textures.SamFurryF6);
		array.add(Textures.SamFurryF7);
		SamFurryF = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.SamFurryB0);
		array.add(Textures.SamFurryB1);
		array.add(Textures.SamFurryB2);
		array.add(Textures.SamFurryB3);
		array.add(Textures.SamFurryB4);
		array.add(Textures.SamFurryB5);
		array.add(Textures.SamFurryB6);
		array.add(Textures.SamFurryB7);
		SamFurryB = new Anim(a, array, speed);
		array.clear();


		//NatachaPowers
		array.add(Textures.NatachaPowersR0);
		array.add(Textures.NatachaPowersR1);
		array.add(Textures.NatachaPowersR2);
		array.add(Textures.NatachaPowersR3);
		array.add(Textures.NatachaPowersR4);
		array.add(Textures.NatachaPowersR5);
		array.add(Textures.NatachaPowersR6);
		array.add(Textures.NatachaPowersR7);
		NatachaPowersR = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.NatachaPowersL0);
		array.add(Textures.NatachaPowersL1);
		array.add(Textures.NatachaPowersL2);
		array.add(Textures.NatachaPowersL3);
		array.add(Textures.NatachaPowersL4);
		array.add(Textures.NatachaPowersL5);
		array.add(Textures.NatachaPowersL6);
		array.add(Textures.NatachaPowersL7);
		NatachaPowersL = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.NatachaPowersF0);
		array.add(Textures.NatachaPowersF1);
		array.add(Textures.NatachaPowersF2);
		array.add(Textures.NatachaPowersF3);
		array.add(Textures.NatachaPowersF4);
		array.add(Textures.NatachaPowersF5);
		array.add(Textures.NatachaPowersF6);
		array.add(Textures.NatachaPowersF7);
		NatachaPowersF = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.NatachaPowersB0);
		array.add(Textures.NatachaPowersB1);
		array.add(Textures.NatachaPowersB2);
		array.add(Textures.NatachaPowersB3);
		array.add(Textures.NatachaPowersB4);
		array.add(Textures.NatachaPowersB5);
		array.add(Textures.NatachaPowersB6);
		array.add(Textures.NatachaPowersB7);
		NatachaPowersB = new Anim(a, array, speed);
		array.clear();

		
		// base mob
		array.add(Textures.mobL0);
		array.add(Textures.mobL1);
		array.add(Textures.mobL2);
		array.add(Textures.mobL3);
		mobL = new Anim(a, array, speed);
		array.clear();
		
		array.add(Textures.mobR0);
		array.add(Textures.mobR1);
		array.add(Textures.mobR2);
		array.add(Textures.mobR3);
		mobR = new Anim(a, array, speed);
		array.clear();
		
		array.add(Textures.mobLAttack0);
		array.add(Textures.mobLAttack1);
		array.add(Textures.mobLAttack2);
		array.add(Textures.mobLAttack3);
		array.add(Textures.mobLAttack4);
		mobLAttack = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.mobRAttack0);
		array.add(Textures.mobRAttack1);
		array.add(Textures.mobRAttack2);
		array.add(Textures.mobRAttack3);
		array.add(Textures.mobRAttack4);
		mobRAttack = new Anim(a, array, speed);
		array.clear();
		
		mobRStop = new Anim(a,Textures.mobR0);
		mobLStop = new Anim(a,Textures.mobL0);
		array.clear();
		
		// leader
		array.add(Textures.leaderL0);
		array.add(Textures.leaderL1);
		array.add(Textures.leaderL2);
		array.add(Textures.leaderL3);
		leaderL = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.leaderR0);
		array.add(Textures.leaderR1);
		array.add(Textures.leaderR2);
		array.add(Textures.leaderR3);
		leaderR = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.leaderLAttack0);
		array.add(Textures.leaderLAttack1);
		array.add(Textures.leaderLAttack2);
		array.add(Textures.leaderLAttack3);
		array.add(Textures.leaderLAttack4);
		leaderLAttack = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.leaderRAttack0);
		array.add(Textures.leaderRAttack1);
		array.add(Textures.leaderRAttack2);
		array.add(Textures.leaderRAttack3);
		array.add(Textures.leaderRAttack4);
		leaderRAttack = new Anim(a, array, speed);
		array.clear();

		leaderRStop = new Anim(a,Textures.leaderR0);
		leaderLStop = new Anim(a,Textures.leaderL0);
		array.clear();

		
		// mushh (acid thrower)
		array.add(Textures.mushhL0);
		array.add(Textures.mushhL1);
		array.add(Textures.mushhL2);
		array.add(Textures.mushhL3);
		mushhL = new Anim(a, array, speed);
		array.clear();
		
		array.add(Textures.mushhR0);
		array.add(Textures.mushhR1);
		array.add(Textures.mushhR2);
		array.add(Textures.mushhR3);
		mushhR = new Anim(a, array, speed);
		array.clear();
		
		mushhStopL = new Anim(a,Textures.mushhL0);
		mushhStopR = new Anim(a,Textures.mushhR0);
		
		array.add(Textures.mushhLAttack0);
		array.add(Textures.mushhLAttack1);
		array.add(Textures.mushhLAttack2);
		array.add(Textures.mushhLAttack3);
		array.add(Textures.mushhLAttack4);
		mushhLAttack = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.mushhRAttack0);
		array.add(Textures.mushhRAttack1);
		array.add(Textures.mushhRAttack2);
		array.add(Textures.mushhRAttack3);
		array.add(Textures.mushhRAttack4);
		mushhRAttack = new Anim(a, array, speed);
		array.clear();
		
		// masher (smoker boy)
		array.add(Textures.masherL0);
		array.add(Textures.masherL1);
		array.add(Textures.masherL2);
		array.add(Textures.masherL3);
		masherL = new Anim(a, array, speed);
		array.clear();
		
		array.add(Textures.masherR0);
		array.add(Textures.masherR1);
		array.add(Textures.masherR2);
		array.add(Textures.masherR3);
		masherR = new Anim(a, array, speed);
		array.clear();
		
		masherStopL = new Anim(a,Textures.masherL0);
		masherStopR = new Anim(a,Textures.masherR0);
		
		array.add(Textures.masherLAttack0);
		array.add(Textures.masherLAttack1);
		array.add(Textures.masherLAttack2);
		array.add(Textures.masherLAttack3);
		array.add(Textures.masherLAttack4);
		masherLAttack = new Anim(a, array, speed);
		array.clear();

		array.add(Textures.masherRAttack0);
		array.add(Textures.masherRAttack1);
		array.add(Textures.masherRAttack2);
		array.add(Textures.masherRAttack3);
		array.add(Textures.masherRAttack4);
		masherRAttack = new Anim(a, array, speed);
		array.clear();
		
		// splattcher (exploder)
		array.add(Textures.splattcherL0);
		array.add(Textures.splattcherL1);
		array.add(Textures.splattcherL2);
		array.add(Textures.splattcherL3);
		splattcherL = new Anim(a, array, speed);
		array.clear();
		
		splattcherStopL = new Anim(a,Textures.splattcherL0);
		splattcherStopR = new Anim(a,Textures.splattcherR0);

		
		array.add(Textures.splattcherR0);
		array.add(Textures.splattcherR1);
		array.add(Textures.splattcherR2);
		array.add(Textures.splattcherR3);
		splattcherR = new Anim(a, array, speed);
		array.clear();		
		
		
		// Mech'arot
		array.add(Textures.bossR0);
		array.add(Textures.bossR1);
		array.add(Textures.bossR2);
		array.add(Textures.bossR3);
		bossR  = new Anim(a,array, 500);
		array.clear();
		
		array.add(Textures.bossL0);
		array.add(Textures.bossL1);
		array.add(Textures.bossL2);
		array.add(Textures.bossL3);
		bossL  = new Anim(a,array, 500);
		array.clear();
		
		// Acid puddle
		array.add(Textures.acidPuddle0);
		array.add(Textures.acidPuddle1);
		array.add(Textures.acidPuddle2);
		array.add(Textures.acidPuddle3);
		array.add(Textures.acidPuddle4);
		acidePuddle   = new Anim(a,array, 300);
		array.clear();
				
		
		// Stops 
		bossRStop  = new Anim(a,Textures.bossR0);
		bossLStop  = new Anim(a,Textures.bossL0);

		array.add(Textures.NickySutterRStop0); array.add(Textures.NickySutterRStop1);
		NickySutterRStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.NickySutterLStop0); array.add(Textures.NickySutterLStop1);
		NickySutterLStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.NickySutterFStop0); array.add(Textures.NickySutterFStop1);
		NickySutterFStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.NickySutterBStop0); array.add(Textures.NickySutterBStop1);
		NickySutterBStop = new Anim(a,	array, 800);  
		array.clear();

		
		array.add(Textures.JackFisherRStop0); array.add(Textures.JackFisherRStop1);
		JackFisherRStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.JackFisherLStop0); array.add(Textures.JackFisherLStop1);
		JackFisherLStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.JackFisherFStop0); array.add(Textures.JackFisherFStop1);
		JackFisherFStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.JackFisherBStop0); array.add(Textures.JackFisherBStop1);
		JackFisherBStop = new Anim(a,	array, 800);  
		array.clear();
		
		
		array.add(Textures.SamFurryRStop0); array.add(Textures.SamFurryRStop1);
		SamFurryRStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.SamFurryLStop0); array.add(Textures.SamFurryLStop1);
		SamFurryLStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.SamFurryFStop0); array.add(Textures.SamFurryFStop1);
		SamFurryFStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.SamFurryBStop0); array.add(Textures.SamFurryBStop1);
		SamFurryBStop = new Anim(a,	array, 800);  
		array.clear();      
		    
		
		array.add(Textures.NatachaPowersRStop0); array.add(Textures.NatachaPowersRStop1);
		NatachaPowersRStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.NatachaPowersLStop0); array.add(Textures.NatachaPowersLStop1);
		NatachaPowersLStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.NatachaPowersFStop0); array.add(Textures.NatachaPowersFStop1);
		NatachaPowersFStop = new Anim(a,	array, 800);  
		array.clear();
		array.add(Textures.NatachaPowersBStop0); array.add(Textures.NatachaPowersBStop1);
		NatachaPowersBStop = new Anim(a,	array, 800);  
		array.clear();
		
		array.add(Textures.mine0);
		array.add(Textures.mine1);
		mine = new Anim(a, array, 1000);
		array.clear();
		
		shadow = new Anim(a, Textures.shadow);
		shadowbig = new Anim(a, Textures.shadowbig);
		karmaRed = new Anim(a, Textures.karmaRed);
		karmaBlue = new Anim(a, Textures.karmaBlue);
		
		lifeCrate = new Anim(a, Textures.lifeCrate);
		quadCrate = new Anim(a, Textures.quadCrate); 
		speedCrate  = new Anim(a, Textures.speedCrate);

		gunCrate = new Anim(a, Textures.gunCrate); 
		flameThrowerCrate = new Anim(a, Textures.flameThrowerCrate); 
		rifleCrate = new Anim(a, Textures.laserRifleCrate); 
		minigunCrate = new Anim(a, Textures.minigunCrate); 
		launcherCrate = new Anim(a, Textures.launcherCrate); 
		shotgunCrate = new Anim(a, Textures.shotgunCrate); 
		smgCrate = new Anim(a, Textures.smgCrate); 
		barricadeCrate = new Anim(a, Textures.barricadeCrate); 
		mineCrate = new Anim(a, Textures.mineCrate); 
		pheromonCrate = new Anim(a, Textures.pheromonCrate); 
		defibCrate = new Anim(a, Textures.defibCrate); 
		turretkitCrate = new Anim(a, Textures.turretkitCrate);
		
		//turret
		turretL = new Anim(a, Textures.turretL);
		turretR = new Anim(a, Textures.turretR);
		turretF = new Anim(a, Textures.turretF);
		turretB = new Anim(a, Textures.turretB);
	
		// Doors
		doorOpened = new Anim(a, Textures.door5);
		doorClosed = new Anim(a, Textures.door0);
		array.add(Textures.door0); 
		array.add(Textures.door1);
		array.add(Textures.door2);
		array.add(Textures.door3);
		array.add(Textures.door4);
		array.add(Textures.door5);
		doorOpening = new Anim(a,	array, 300);  
		array.clear();
		
		array.add(Textures.door5); 
		array.add(Textures.door4);
		array.add(Textures.door3);
		array.add(Textures.door2);
		array.add(Textures.door1);
		array.add(Textures.door0);
		doorClosing = new Anim(a,	array, 300);  
		array.clear();
		
		array.add(Textures.jeep0); 
		array.add(Textures.jeep1);
		jeep = new Anim(a,	array, 1000);  
		array.clear();
		
		array.add(Textures.cryotube0); 
		array.add(Textures.cryotube1);
		array.add(Textures.cryotube2);
		array.add(Textures.cryotube3);
		cryoTube = new Anim(a,	array, 1000);  
		array.clear();
		
		array.add(Textures.noredCore0); 
		array.add(Textures.noredCore1);
		array.add(Textures.noredCore2);
		array.add(Textures.noredCore3);
		noredCore  		= new Anim(a, array, 800);
		array.clear();
		
		array.add(Textures.noredTerminal0); 
		array.add(Textures.noredTerminal1);
		noredTerminal 	= new Anim(a, array, 800);
		array.clear();

		array.add(Textures.noredNode0); 
		array.add(Textures.noredNode1);
		noredNode 		= new Anim(a, array, 500);
		array.clear();

		array.add(Textures.noredLauncher0); 
		array.add(Textures.noredLauncher1);
		noredLauncher 	= new Anim(a, array, 500);
		array.clear();
				
		// Nored off
		noredTerminalOff = new Anim(a, Textures.noredTerminalOff); 
		noredNodeOff = new Anim(a, Textures.noredNodeOff); 
		noredLauncherOff = new Anim(a, Textures.noredLauncherOff);

		array.add(Textures.water1_0); 
		array.add(Textures.water1_1);
		water1 = new Anim(a, array, 800);
		array.clear();
		
		array.add(Textures.water2_0); 
		array.add(Textures.water2_1);
		water2 = new Anim(a, array, 800);
		array.clear();
		
		array.add(Textures.water3_0); 
		array.add(Textures.water3_1);
		water3 = new Anim(a, array, 800);
		array.clear();
		
		array.add(Textures.water4_0); 
		array.add(Textures.water4_1);
		water4 = new Anim(a, array, 800);
		array.clear();
		
		array.add(Textures.water5_0); 
		array.add(Textures.water5_1);
		water5 = new Anim(a, array, 800);
		array.clear();
		
		array.add(Textures.water6_0); 
		array.add(Textures.water6_1);
		water6 = new Anim(a, array, 800);
		array.clear();
		
		array.add(Textures.water7_0); 
		array.add(Textures.water7_1);
		water7 = new Anim(a, array, 800);
		array.clear();
		
		array.add(Textures.water8_0); 
		array.add(Textures.water8_1);
		water8 = new Anim(a, array, 800);
		array.clear();
		
		array.add(Textures.water9_0); 
		array.add(Textures.water9_1);
		water9 = new Anim(a, array, 800);
		array.clear();
		
		kraken = new Anim(a, Textures.kraken);
	}
}
