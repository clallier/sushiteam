package game.entity;

import engine.Entity;
import game.behavior.LaserSource;
import game.behavior.Temporary;

public class LaserMine extends Entity{

	private Entity src;

	public LaserMine(Entity src) {
		this.src = src;
	}

	@Override
	protected void initFixture() {
		
	}
	
	@Override
	protected void initActions() {
		createBehavior(new LaserSource(src));
		Temporary t = (Temporary) createBehavior(new Temporary());
		t.setTimer(200);
	}

}
