package game.entity;

import engine.Entity;
import game.gui.ControlGUI;

public class ControlConfigurator extends Entity { 
	
	@Override
	protected void initFixture() {
	}
	
	@Override
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		createBehavior(ControlGUI.class.getName());
	}

}
