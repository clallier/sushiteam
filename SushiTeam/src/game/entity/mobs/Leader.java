package game.entity.mobs;

import engine.render.OrientedAnim;
import game.behavior.AnimSwapper;
import game.behavior.tags.LeaderBehavior;
import game.constants.Constants;
import game.constants.Models;

import com.badlogic.gdx.utils.ObjectMap;

public class Leader extends Mob{


	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new LeaderBehavior());
		initFsm(null);
	}

	
	protected void initTexture() {
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();

		dammage.setValues(Constants.leaderHP,	0);
		anims.put("default", Models.leaderStop);
		anims.put("running", Models.leader);
		anims.put("bash", Models.leaderBash);
		box.setAsBox(Constants.mobSize.x, Constants.mobSize.y);
		body.setDensity(10);
		setSize(Constants.mobSize.x, Constants.mobSize.y);
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		swapper.setMod("shadow", Models.shadow);
	}
}
