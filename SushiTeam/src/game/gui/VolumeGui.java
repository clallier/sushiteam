package game.gui;

import engine.Entity;

public class VolumeGui extends Entity{

	@Override
	protected void initFixture() {
		
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new VolumeButtons());
	}
}
