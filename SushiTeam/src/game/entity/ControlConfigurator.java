package game.entity;

import engine.entity.Entity;
import game.gui.ControlGUI;

public class ControlConfigurator extends Entity { 
	
	@Override
	protected void initFixture() {
	}
	
	@Override
	protected void initActions() {
		createBehavior(new ControlGUI());
	}

}
