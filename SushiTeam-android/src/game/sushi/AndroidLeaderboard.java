package game.sushi;

import game.ILeaderboard;
import android.app.Activity;
import android.content.Intent;

public class AndroidLeaderboard extends Activity implements ILeaderboard{


	public AndroidLeaderboard(String url){
	}
	
	@Override
	public void submitScore(String leaderboard, String name, int score) {
	}

	@Override
	public void getLeaderboard(String leaderboard) {
	}
	
	@Override
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
		
	}

	@Override
	public void sumbitCallback(boolean success) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void leaderBoardCallback(boolean success, String data) {
		// TODO Auto-generated method stub
		
	}

}
