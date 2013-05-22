package game.client;

import com.google.gwt.http.client.URL;

import game.Leaderboard;

public class WebLeaderboard extends Leaderboard {

	@Override
	protected String encode(String content, String encoding) {
		return URL.encode(content);
	}

}
