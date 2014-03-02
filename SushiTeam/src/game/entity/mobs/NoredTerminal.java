package game.entity.mobs;

import com.badlogic.gdx.utils.ObjectMap;

import engine.SimulationController;
import engine.message.ShowAnimation;
import engine.render.OrientedAnim;
import game.behavior.AnimSwapper;
import game.constants.Constants;
import game.constants.Models;
import game.gui.MobGUI;

public class NoredTerminal extends Nored {
	
	@Override
	protected void initActions() {
		super.initActions();
		getDammage().setValues(Constants.noredTerminalHP, 0);
	}
	
	@Override
	protected void initTexture() {
		float s = SimulationController.TILE_SIZE;
		ObjectMap<String, OrientedAnim> anims = new ObjectMap<String, OrientedAnim>();
		
		anims.put("default", Models.noredTerminal);
		anims.put("off", Models.noredTerminalOff);
		setSize(2*s, s);
		
		swapper = (AnimSwapper) createBehavior(new AnimSwapper(anims));
	}
	
	@Override
	protected void deconnect() {
		super.deconnect();
		swapper.handleMessage(new ShowAnimation(mId, "off", -1));
		removeBehavior(MobGUI.class);
	}

}
