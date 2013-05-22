package game.client;

import com.google.gwt.jsonp.client.JsonpRequestBuilder;
import com.google.gwt.user.client.rpc.AsyncCallback;

import game.ILeaderboard;

public class WebLeaderboard implements ILeaderboard {

	JsonpRequestBuilder builder;
	private String url;

	public WebLeaderboard(String url){
		this.url = url;
		builder = new JsonpRequestBuilder();
	}

	@Override
	public void submitScore(String leaderboard, String name, int score) {
		builder.send(url+ " " + score,new AsyncCallback<Void>() {
			@Override
			public void onSuccess(Void result) {
				sumbitCallback(true);
			}

			@Override
			public void onFailure(Throwable caught) {
				sumbitCallback(false);
			}
		}); //TODO
	}

	@Override
	public void sumbitCallback(boolean success) {
		// TODO Auto-generated method stub
	}

	@Override
	public void getLeaderboard(String leaderboard) {
		builder.requestString(url+"", new AsyncCallback<String>() {
			@Override
			public void onSuccess(String result) {
				leaderBoardCallback(true, result);
			}

			@Override
			public void onFailure(Throwable caught) {
				leaderBoardCallback(false, null);
			}
		});
	}


	@Override
	public void leaderBoardCallback(boolean success, String data) {

	}

}
