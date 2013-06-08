package game.entity;

import engine.entity.Entity;
import game.behavior.ScoreGUI;

public class ScoreScreen extends Entity{

	private float score;
	private int wave;
	private int time;
	private int combo;

	public ScoreScreen(float gameScore,int wave,int time,int combo) {
		this.score = gameScore;
		this.time = time;
		this.wave = wave;
		this.combo = combo;
	}

	@Override
	protected void initFixture() {
		
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		createBehavior(new ScoreGUI(score,wave,time,combo));
	}
		
}
