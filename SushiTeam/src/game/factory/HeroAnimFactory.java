package game.factory;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ObjectMap;

import engine.render.OrientedAnim;
import game.constants.Constants;
import game.constants.Constants.HeroIdentity;
import game.constants.Models;
import game.constants.Textures;

public class HeroAnimFactory {
	public static ObjectMap<String, OrientedAnim> create(HeroIdentity hero) {
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		
		if(hero == HeroIdentity.NatachaPowers) {
			anims.put("default",new OrientedAnim(Models.WinterShieldStop));
			anims.put("running",new OrientedAnim(Models.WinterShield));
		}
		else if(hero == HeroIdentity.NickySutter) {
			anims.put("default",new OrientedAnim(Models.DragonNinjaStop));
			anims.put("running",new OrientedAnim(Models.DragonNinja));
		}
		else if(hero == HeroIdentity.JackFisher) {
			anims.put("default",new OrientedAnim(Models.BlackRoninStop));
			anims.put("running",new OrientedAnim(Models.BlackRonin));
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
