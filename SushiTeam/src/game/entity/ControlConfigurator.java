package game.entity;

import engine.entity.Entity;
import engine.gui.ControlGUI;
import game.Constants;

public class ControlConfigurator extends Entity { 
	
	@Override
	protected void initFixture() {
	}
	
	@Override
	protected void initActions() {
		ControlGUI ctrlGUI = (ControlGUI)createBehavior(new ControlGUI());
		ctrlGUI.setVersion(Constants.version);
	}

}
