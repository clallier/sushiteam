package game;

import com.badlogic.gdx.utils.Array;

public interface ILeaderboard {
	int REQUEST_LEADERBOARD = 1;
	public void submitScore(String leaderboard,String name, int score);
	public void sumbitCallback(boolean success);

	public void getLeaderboard(String leaderboard);
	public void leaderBoardCallback(boolean success,String data);

	public Array<String> getNames();
	public Array<String> getScores();

}
