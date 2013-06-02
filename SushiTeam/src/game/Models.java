package game;

import com.badlogic.gdx.math.Vector2;

import engine.Assets;
import engine.HotPoint;
import engine.OrientedAnim;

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
	public static OrientedAnim mobBash;

	public static OrientedAnim mine;
	public static OrientedAnim boss;
	public static OrientedAnim bossStop;

	public static void load(Assets a){
		mine = new OrientedAnim( Anims.mine, Anims.mine, Anims.mine, Anims.mine);

		DragonNinja = new OrientedAnim( 		Anims.NickySutterB,  		Anims.NickySutterF, 		Anims.NickySutterR,  		Anims.NickySutterL);
		DragonNinjaStop = new OrientedAnim( 	Anims.NickySutterBStop,  	Anims.NickySutterFStop, 	Anims.NickySutterRStop,  	Anims.NickySutterLStop);
		WinterShield = new OrientedAnim( 		Anims.NatachaPowersB,  		Anims.NatachaPowersF, 		Anims.NatachaPowersR,  		Anims.NatachaPowersL);  
		WinterShieldStop = new OrientedAnim( 	Anims.NatachaPowersBStop,  	Anims.NatachaPowersFStop, 	Anims.NatachaPowersRStop,  	Anims.NatachaPowersLStop);
		BlackRonin = new OrientedAnim( 			Anims.JackFisherB,  		Anims.JackFisherF, 			Anims.JackFisherR,  		Anims.JackFisherL);  
		BlackRoninStop = new OrientedAnim( 		Anims.JackFisherBStop,  	Anims.JackFisherFStop, 		Anims.JackFisherRStop,  	Anims.JackFisherLStop);
		TheFurry = new OrientedAnim( 			Anims.SamFurryB,  			Anims.SamFurryF, 			Anims.SamFurryR,  			Anims.SamFurryL);  
		TheFurryStop = new OrientedAnim( 		Anims.SamFurryBStop,  		Anims.SamFurryFStop, 		Anims.SamFurryRStop,  		Anims.SamFurryLStop);


		boss = new OrientedAnim( Anims.bossR,  Anims.bossR, Anims.bossR,  Anims.bossR); 
		bossStop = new OrientedAnim( Anims.bossRStop,  Anims.bossRStop, Anims.bossRStop,  Anims.bossRStop); 

		mob = new OrientedAnim( Anims.mobL,  Anims.mobL, Anims.mobL,  Anims.mobL);
		mobBash = new OrientedAnim(Anims.mobB)
		Vector2 E = new Vector2(-1,0);
		Vector2 W = new Vector2(-1,0);
		Vector2 N = new Vector2(-1,0);
		Vector2 S = new Vector2(8,10);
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
		DragonNinja.addMod("weapon", new HotPoint(N,S,E,W));
		DragonNinjaStop.addMod("weapon", new HotPoint(N,S,E,W));
		WinterShield.addMod("weapon", new HotPoint(N,S,E,W));
		WinterShieldStop.addMod("weapon", new HotPoint(N,S,E,W));
		BlackRonin.addMod("weapon", new HotPoint(N,S,E,W));
		BlackRoninStop.addMod("weapon", new HotPoint(N,S,E,W));
		TheFurry.addMod("weapon", new HotPoint(N,S,E,W));
		TheFurryStop.addMod("weapon", new HotPoint(N,S,E,W));
	}

}
