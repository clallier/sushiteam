package game.entity;

import engine.Entity;
import game.gui.HeroesGUI;

public class GUI extends Entity{

	@Override
	protected void initFixture() {
		// TODO Auto-generated method stub
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		createBehavior(HeroesGUI.class.getName());
	}

}
