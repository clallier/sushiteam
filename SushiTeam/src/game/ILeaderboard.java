package game;

import com.badlogic.gdx.utils.Array;

import engine.SimulationController;

public interface ILeaderboard {
	int REQUEST_LEADERBOARD = 1;
	public void init(SimulationController sim);

	public void submitScore(String leaderboard, PlayerScore player);
	public void sumbitCallback(boolean success);

	public void getLeaderboard(String leaderboard);
	public void leaderBoardCallback(boolean success,String data);

	public Array<PlayerScore> getScores();

}
