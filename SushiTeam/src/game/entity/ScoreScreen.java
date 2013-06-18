package game.entity;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Gdx;

import engine.entity.Entity;
import game.behavior.score.AndroidScoreGUI;
import game.behavior.score.DesktopScoreGUI;

public class ScoreScreen extends Entity {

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
		if(Gdx.app.getType() == ApplicationType.Android)
			createBehavior(new AndroidScoreGUI(score,wave,time,combo));
		else 
			createBehavior(new DesktopScoreGUI(score,wave,time,combo));
	}
}
