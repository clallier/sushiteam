package game.entity.mobs;

import engine.render.OrientedAnim;
import game.behavior.AnimSwapper;
import game.behavior.SlowFog;
import game.constants.Constants;
import game.constants.Models;

import com.badlogic.gdx.utils.ObjectMap;

public class Potatoe extends Mob {

	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new SlowFog());
		initFsm(null);
	}
	
	@Override
	protected void initTexture () {
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();

		dammage.setValues(Constants.masherHP,	0);
		anims.put("default", Models.masherStop);
		anims.put("running", Models.masher);
		anims.put("bash", Models.masherBash);
		box.setAsBox(Constants.masherSize.x, Constants.masherSize.y);
		setSize(Constants.masherSize.x, Constants.masherSize.y);
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
		
		swapper.setMod("karma", Models.karmaRed);
		setFovRadius(6f);
	}
}
