package game.entity;

import engine.entity.Entity;
import game.behavior.PersoSelectorGUI;

public class PersoSelector extends Entity {

	@Override
	protected void initFixture() {
		// TODO Auto-generated method stub
	}
	
	@Override
	protected void initActions() {
		PersoSelectorGUI GUI = (PersoSelectorGUI)createBehavior(new PersoSelectorGUI());
	}


}
