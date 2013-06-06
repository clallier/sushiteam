package game.gui;

import engine.Entity;
import engine.VolumeBehavior;


public class VolumeWidget extends Entity{

	@Override
	protected void initFixture() {
		
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new VolumeBehavior());
	}
}
