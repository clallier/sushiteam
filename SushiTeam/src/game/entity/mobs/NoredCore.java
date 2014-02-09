package game.entity.mobs;

import engine.SimulationController;
import engine.render.OrientedAnim;
import game.SushiController;
import game.behavior.AnimSwapper;
import game.constants.Constants;
import game.constants.Models;

import com.badlogic.gdx.utils.ObjectMap;

public class NoredCore extends Nored {
	
	@Override
	protected void initActions() {
		super.initActions();
		getDammage().setValues(Constants.noredCoreHP, 0);
	}
	
	@Override
	protected void initTexture() {
		float s = SimulationController.TILE_SIZE;
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		
		anims.put("default", Models.noredCore);
		setSize(2*s, s);
		
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
		r.setOffset(0, SushiController.TILE_SIZE/2);
	}

}
