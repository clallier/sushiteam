package game.entity;

import engine.entity.Entity;
import game.gui.HeroesGUI;

public class GUI extends Entity{

	@Override
	protected void initFixture() {
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new HeroesGUI());
	}

}
