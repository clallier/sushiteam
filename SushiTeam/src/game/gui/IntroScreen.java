package game.gui;

import engine.entity.Entity;

public class IntroScreen extends Entity{

	@Override
	protected void initFixture() {
		
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new IntroLayout());
		
	}

}
