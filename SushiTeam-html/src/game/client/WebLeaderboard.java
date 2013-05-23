package game.client;

import game.Leaderboard;

import com.badlogic.gdx.Gdx;
import com.google.gwt.http.client.URL;

public class WebLeaderboard extends Leaderboard {

	@Override
	protected String encode(String content, String encoding) {
		return URL.encode(content);
	}

	@Override
	public void leaderBoardCallback(boolean success, String data) {
		super.leaderBoardCallback(success, data);
		if(success){
			Gdx.app.debug("get scores success", data);
		}else{
			Gdx.app.debug("get scores failure", data);
		}
	}

	
	
}
