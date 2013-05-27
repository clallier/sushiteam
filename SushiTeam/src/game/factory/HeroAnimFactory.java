package game.factory;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ObjectMap;

import engine.OrientedAnim;
import game.Constants;
import game.Constants.HeroIdentity;
import game.Models;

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
	
	public static ObjectMap<String, OrientedAnim> createFromInt(int i) {
		int r = i % Constants.HeroIdentity.values().length;
		return create(Constants.HeroIdentity.values()[r]);
	}
	
	public static ObjectMap<String, OrientedAnim> createRandom() {
		int r = MathUtils.random.nextInt(Constants.HeroIdentity.values().length);
		return createFromInt(r);
	}
}
