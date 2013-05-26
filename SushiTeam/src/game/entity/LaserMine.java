package game.entity;

import engine.Entity;
import game.behavior.LaserSource;
import game.behavior.Temporary;

public class LaserMine extends Entity{

	@Override
	protected void initFixture() {
		
	}
	
	@Override
	protected void initActions() {
		createBehavior(new LaserSource());
		Temporary t = (Temporary) createBehavior(new Temporary());
		t.setTimer(200);
	}

}
