package game;

import com.badlogic.gdx.math.Vector2;

import engine.HotPoint;
import engine.OrientedTexture;

public class Models {

	public static OrientedTexture hero;
	public static OrientedTexture gun;
	public static OrientedTexture smg;

	public static OrientedTexture shotgun ;
	public static OrientedTexture rocketLauncher ;
	public static OrientedTexture flameThrower ;
	public static OrientedTexture minigun ;
	public static OrientedTexture dualgun;

	
	public static void load(){
		hero = new OrientedTexture("", "", Textures.bikiniR, "");
		
		Vector2 v = new Vector2(0,0);
		gun = new OrientedTexture("","",Textures.gun,"",new HotPoint(v,v,v,v));
		
		smg = new OrientedTexture("","",Textures.smg,"");
		shotgun = new OrientedTexture("","",Textures.shotgun,"");
		rocketLauncher = new OrientedTexture("","",Textures.launcher,"");
		flameThrower = new OrientedTexture("","",Textures.flameThrower,"");
		minigun = new OrientedTexture("","",Textures.minigun,"");
		dualgun = new OrientedTexture("","",Textures.dualgun,"");

		Vector2 p = new Vector2(18,19);
		hero.addMod("weapon", new HotPoint(p,p,p,p));
	}
	
}
