package game;

import com.badlogic.gdx.math.Vector2;

import engine.HotPoint;
import engine.OrientedTexture;

public class Models {

	public static OrientedTexture hero;
	public static OrientedTexture gun;
	public static OrientedTexture smg;

	public static OrientedTexture shotgun ;
	public static OrientedTexture rocketLauncher;
	public static OrientedTexture flameThrower ;
	public static OrientedTexture minigun ;
	public static OrientedTexture dualgun;
	public static OrientedTexture laserRiffle;
	public static OrientedTexture mob;
	
	public static void load(){
		hero = new OrientedTexture( Textures.bikiniR,  Textures.bikiniR, Textures.bikiniR,  Textures.bikiniR);
		
		mob = new OrientedTexture( Textures.mobL,  Textures.mobL, Textures.mobL,  Textures.mobL);
		
		Vector2 v = new Vector2(-1,0);
		gun = new OrientedTexture(Textures.gun,Textures.gun,Textures.gun,Textures.gun,new HotPoint(v,v,v,v));
		
		v = new Vector2(-3,2);
		smg = new OrientedTexture(Textures.smg,Textures.smg,Textures.smg,Textures.smg,new HotPoint(v,v,v,v));
		
		v = new Vector2(-1,1);
		shotgun = new OrientedTexture(Textures.shotgun,Textures.shotgun,Textures.shotgun,Textures.shotgun,new HotPoint(v,v,v,v));
		
		v = new Vector2(-2,2);
		rocketLauncher = new OrientedTexture(Textures.launcher,Textures.launcher,Textures.launcher,Textures.launcher,new HotPoint(v,v,v,v));
		
		v = new Vector2(0,6);
		flameThrower = new OrientedTexture(Textures.flameThrower,Textures.flameThrower,Textures.flameThrower,Textures.flameThrower,new HotPoint(v,v,v,v));
		
		v = new Vector2(0,6);
		minigun = new OrientedTexture(Textures.minigun,Textures.minigun,Textures.minigun,Textures.minigun,new HotPoint(v,v,v,v));
		
		v = new Vector2(-1,0);
		dualgun = new OrientedTexture(Textures.dualgun,Textures.dualgun,Textures.dualgun,Textures.dualgun,new HotPoint(v,v,v,v));
		
		v = new Vector2(-2,-1);
		laserRiffle = new OrientedTexture(Textures.laserRifle,Textures.laserRifle,Textures.laserRifle,Textures.laserRifle,new HotPoint(v,v,v,v));

		Vector2 p = new Vector2(18,19);
		hero.addMod("weapon", new HotPoint(p,p,p,p));
	}
	
}
