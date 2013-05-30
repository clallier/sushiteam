package game.client;

import game.Leaderboard;
import game.PlayerScore;

import com.google.gwt.http.client.URL;
import com.google.gwt.jsonp.client.JsonpRequestBuilder;
import com.google.gwt.user.client.rpc.AsyncCallback;

public class WebLeaderboard extends Leaderboard {

	@Override
	protected String encode(String content, String encoding) {
		return URL.encode(content);
	}
	
	@Override
	public void submitScore(String leaderboard, PlayerScore p) {
		String r = url+"?game=lonestars-"+leaderboard+"&type=post&name="+p.name+"&score="+p.score+"&comboTime"+p.maxComboTime+"&time"+p.time+"level"+p.lvl;
		r = encode(r, "utf-8");
		JsonpRequestBuilder builder = new JsonpRequestBuilder();
		builder.requestString(r, new AsyncCallback<String>() {
			public void onFailure(Throwable throwable) {
				sumbitCallback(false);
			}
			public void onSuccess(String result) {
				sumbitCallback(true);
			}
		});
	}
	
	@Override
	public void getLeaderboard(String leaderboard) {
		String r = url+"?game=lonestars-"+leaderboard;
		r = encode(r, "utf-8");
		
		JsonpRequestBuilder builder = new JsonpRequestBuilder();
		builder.requestString(r, new AsyncCallback<String>() {
			public void onFailure(Throwable throwable) {
				leaderBoardCallback(false,throwable.getMessage());
			}
			public void onSuccess(String result) {
				leaderBoardCallback(true,result);
			}
		});
	}


	

}
