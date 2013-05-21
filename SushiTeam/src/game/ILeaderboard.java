package game;

public interface ILeaderboard {
	int REQUEST_LEADERBOARD = 1;
	public void submitScore(String leaderboard,String name, int score);
	public void sumbitCallback(boolean success);

	public void getLeaderboard(String leaderboard);
	public void leaderBoardCallback(boolean success,String data);

}
