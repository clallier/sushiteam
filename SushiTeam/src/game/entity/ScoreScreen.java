package game.entity;

import engine.Entity;
import game.behavior.ScoreGUI;

public class ScoreScreen extends Entity{

	private float score;

	public ScoreScreen(float gameScore) {
		this.score = gameScore;
	}

	@Override
	protected void initFixture() {
		
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new ScoreGUI(score, 0, 0));
	}
		
}
