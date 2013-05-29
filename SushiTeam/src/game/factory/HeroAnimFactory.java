package game.factory;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ObjectMap;

import engine.OrientedAnim;
import game.Constants;
import game.Constants.HeroIdentity;
import game.Models;
import game.Textures;

public class HeroAnimFactory {
	public static ObjectMap<String, OrientedAnim> create(HeroIdentity hero) {
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		
		if(hero == HeroIdentity.NatachaPowers) {
			anims.put("default",Models.WinterShieldStop);
			anims.put("running",Models.WinterShield);
		}
		else if(hero == HeroIdentity.NickySutter) {
			anims.put("default",Models.DragonNinjaStop);
			anims.put("running",Models.DragonNinja);
		}
		else if(hero == HeroIdentity.JackFisher) {
			anims.put("default",Models.BlackRoninStop);
			anims.put("running",Models.BlackRonin);
		}
		else if(hero == HeroIdentity.SamFurry) {
			anims.put("default",Models.TheFurryStop);
			anims.put("running",Models.TheFurry);
		}
		return anims;
	}
	
	public static String getPortrait(HeroIdentity hero){
		if(hero == HeroIdentity.NatachaPowers) {
			return Textures.NatachaPowersPortrait;
		}
		else if(hero == HeroIdentity.NickySutter) {
			return Textures.NickySutterPortrait;
		}
		else if(hero == HeroIdentity.JackFisher) {
			return Textures.JackFisherPortrait;
		}
		else if(hero == HeroIdentity.SamFurry) {
			return Textures.SamFurryPortrait;

		}
		return "";
	}
	
	public static ObjectMap<String, OrientedAnim> createFromInt(int i) {
		int r = i % Constants.HeroIdentity.values().length;
		return create(Constants.HeroIdentity.values()[r]);
	}
	
	public static ObjectMap<String, OrientedAnim> createRandom() {
		int r = MathUtils.random.nextInt(Constants.HeroIdentity.values().length);
		return createFromInt(r);
	}
}
