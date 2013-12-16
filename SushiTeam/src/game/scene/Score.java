package game.scene;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.scene.Scene;
import game.PlayerScore;
import game.constants.Constants;
import game.entity.ScoreScreen;

public class Score extends Scene{
	PlayerScore score;
	
	public void setScore(PlayerScore score) {
		this.score = score;
	}
	
	public Score(SimulationController c) {
		super(c);
	}

	@Override
	public void onStart(Vector2 pos) {
		score = GlobalVariables.score;
		getSim().getBoard().getLeaderboard(getSim().getBoard().leaderboardName()+"-"+Constants.nbPlayer);
		getSim().registerEntity(new ScoreScreen(score.score,score.lvl,(int)score.time,(int)score.maxComboTime),new Vector2());
	}

	@Override
	public void onPause() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onStop() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onUpdate(float dt) {
		// TODO Auto-generated method stub
		
	}

}
