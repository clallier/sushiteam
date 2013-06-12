package game.gui;

import engine.entity.GUI;

public class SushiGUI extends GUI {

	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new SushiHeroesGUI());
	}


}
