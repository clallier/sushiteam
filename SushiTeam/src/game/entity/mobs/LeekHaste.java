package game.entity.mobs;

import game.behavior.HasteAura;
import game.constants.Models;

public class LeekHaste extends Leek {
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new HasteAura());
		initFsm(null);
	}
	
	
	@Override
	protected void initTexture () {
		super.initTexture();
		swapper.setMod("karma", Models.karmaBlue);
		setFovRadius(6f);
	}
}
