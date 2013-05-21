package game;

public class DesktopLeaderboard implements ILeaderboard{
	
	String url;
	public DesktopLeaderboard(String url) {
		this.url = url;
	}
	@Override
	public void submitScore(String leaderboard, String name, int score) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void sumbitCallback(boolean success) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void getLeaderboard(String leaderboard) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void leaderBoardCallback(boolean success, String data) {
		// TODO Auto-generated method stub
		
	}

}
