package game;

import com.badlogic.gdx.utils.Array;

import engine.SimulationController;

public interface ILeaderboard {
	int REQUEST_LEADERBOARD = 1;
	public void init(SimulationController sim);

	public void submitScore(String leaderboard,String name, int score);
	public void sumbitCallback(boolean success);

	public void getLeaderboard(String leaderboard);
	public void leaderBoardCallback(boolean success,String data);

	public Array<String> getNames();
	public Array<String> getScores();

}
