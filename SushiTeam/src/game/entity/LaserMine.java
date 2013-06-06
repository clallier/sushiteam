package game.entity;

import engine.Entity;
import engine.Temporary;
import game.behavior.LaserSource;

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
