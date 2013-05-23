package game;

import com.badlogic.gdx.math.Vector2;

import engine.Assets;
import engine.HotPoint;
import engine.OrientedAnim;

public class Models {

	public static OrientedAnim hero;
	public static OrientedAnim gun;
	public static OrientedAnim smg;

	public static OrientedAnim shotgun ;
	public static OrientedAnim rocketLauncher;
	public static OrientedAnim flameThrower ;
	public static OrientedAnim minigun ;
	public static OrientedAnim dualgun;
	public static OrientedAnim laserRiffle;
	public static OrientedAnim mob;
	public static OrientedAnim mine;
	public static OrientedAnim heroStop;
	public static OrientedAnim boss;
	public static OrientedAnim bossStop;
	
	public static void load(Assets a){
		mine = new OrientedAnim( Anims.mine, Anims.mine, Anims.mine, Anims.mine);
		
		hero = new OrientedAnim( Anims.bikiniR,  Anims.bikiniR, Anims.bikiniR,  Anims.bikiniR);
		heroStop = new OrientedAnim( Anims.bikiniStop,  Anims.bikiniStop, Anims.bikiniStop,  Anims.bikiniStop);

		boss = new OrientedAnim( Anims.bossR,  Anims.bossR, Anims.bossR,  Anims.bossR); 
		bossStop = new OrientedAnim( Anims.bossRStop,  Anims.bossRStop, Anims.bossRStop,  Anims.bossRStop); 
		
		mob = new OrientedAnim( Anims.mobL,  Anims.mobL, Anims.mobL,  Anims.mobL);
		
		Vector2 v = new Vector2(-1,0);
		gun = new OrientedAnim(a,Textures.gun,Textures.gun,Textures.gun,Textures.gun,new HotPoint(v,v,v,v));
		
		v = new Vector2(-3,2);
		smg = new OrientedAnim(a,Textures.smg,Textures.smg,Textures.smg,Textures.smg,new HotPoint(v,v,v,v));
		
		v = new Vector2(-1,1);
		shotgun = new OrientedAnim(a,Textures.shotgun,Textures.shotgun,Textures.shotgun,Textures.shotgun,new HotPoint(v,v,v,v));
		
		v = new Vector2(-2,2);
		rocketLauncher = new OrientedAnim(a,Textures.launcher,Textures.launcher,Textures.launcher,Textures.launcher,new HotPoint(v,v,v,v));
		
		v = new Vector2(0,6);
		flameThrower = new OrientedAnim(a,Textures.flameThrower,Textures.flameThrower,Textures.flameThrower,Textures.flameThrower,new HotPoint(v,v,v,v));
		
		v = new Vector2(0,6);
		minigun = new OrientedAnim(a,Textures.minigun,Textures.minigun,Textures.minigun,Textures.minigun,new HotPoint(v,v,v,v));
		
		v = new Vector2(-1,0);
		dualgun = new OrientedAnim(a,Textures.dualgun,Textures.dualgun,Textures.dualgun,Textures.dualgun,new HotPoint(v,v,v,v));
		
		v = new Vector2(-2,-1);
		laserRiffle = new OrientedAnim(a,Textures.laserRifle,Textures.laserRifle,Textures.laserRifle,Textures.laserRifle,new HotPoint(v,v,v,v));

		Vector2 p = new Vector2(18,19);
		hero.addMod("weapon", new HotPoint(p,p,p,p));
	}
	
}
