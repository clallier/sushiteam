package game.entity.mobs;

import com.badlogic.gdx.utils.ObjectMap;

import engine.render.OrientedAnim;
import game.behavior.AnimSwapper;
import game.constants.Constants;
import game.constants.Models;

public class Leek extends Mob {
	@Override
	protected void initActions() {
		super.initActions();
		initFsm(null);
	}
	
	protected void initTexture () {
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		
		anims.put("default", Models.mobStop);
		anims.put("running", Models.mob);
		anims.put("bash", Models.mobBash);
		box.setAsBox(Constants.mobSize.x, Constants.mobSize.y);
		setSize(Constants.mobSize.x, Constants.mobSize.y);
		
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
	}
}
