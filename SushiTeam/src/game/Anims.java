package game;

import com.badlogic.gdx.utils.Array;

import engine.Assets;
import engine.behavior.Anim;

public class Anims {
	public static Anim mobL = null;
	public static Anim bikiniR = null;
	public static Anim mine = null;
	public static Anim bikiniStop;
	public static Anim bossR = null;
	public static Anim bossRStop = null;
	
	public static void load(Assets a){
		Array<String> array = new Array<String>();
		
		array.add(Textures.bikiniR0);
		array.add(Textures.bikiniR1);
		array.add(Textures.bikiniR2);
		array.add(Textures.bikiniR3);
		array.add(Textures.bikiniR4);
		array.add(Textures.bikiniR5);
		array.add(Textures.bikiniR6);
		array.add(Textures.bikiniR7);
		bikiniR = new Anim(a,array,200);
		Array<String> boss = new Array<String>();
		
		boss.add(Textures.bossR0);
		boss.add(Textures.bossR1);
		boss.add(Textures.bossR2);
		boss.add(Textures.bossR3);

		bossR  = new Anim(a,boss, 500);
		bossRStop  = new Anim(a,Textures.bossR0);

		bikiniStop = new Anim(a,Textures.bikiniR5);

		
		mobL = new Anim(a,Textures.mobL);
		
		array.clear();
		array.add(Textures.mine0);
		array.add(Textures.mine1);
		
		mine = new Anim(a, array, 1000);
		
	}
}
