package game.entity.mobs;

import engine.render.OrientedAnim;
import game.Constants;
import game.Models;
import game.behavior.collision.Bash;
import game.behavior.weapon.MobSuicide;

import com.badlogic.gdx.utils.ObjectMap;

public class Tomato extends Mob {
	
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new MobSuicide());
		initFsm(null);
	}
	
	protected void initTexture() {
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();


			removeBehavior(Bash.class);
			anims.put("default", Models.SplatcherStop);
			anims.put("running", Models.Splatcher);
			dammage.setValues(Constants.bombersHP,	0);
			box.setAsBox(Constants.splatcherSize.x, Constants.splatcherSize.y);
			setSize(Constants.splatcherSize.x, Constants.splatcherSize.y);
	}
	
}
