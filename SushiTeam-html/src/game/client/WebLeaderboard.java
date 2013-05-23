package game.client;

import game.Leaderboard;

import com.google.gwt.core.client.JavaScriptObject;
import com.google.gwt.http.client.URL;
import com.google.gwt.jsonp.client.JsonpRequestBuilder;
import com.google.gwt.user.client.rpc.AsyncCallback;

public class WebLeaderboard extends Leaderboard {

	@Override
	protected String encode(String content, String encoding) {
		return URL.encode(content);
	}
	
	@Override
	public void submitScore(String leaderboard, String name, int score) {
		String r = url+"?game=lonestars-"+leaderboard+"&type=post&name="+name+"&score="+score;
		r = encode(r, "utf-8");
		
		System.out.println("submit " + r);
		JsonpRequestBuilder builder = new JsonpRequestBuilder();
		builder.requestString(r, new AsyncCallback<String>() {
			public void onFailure(Throwable throwable) {
				System.out.println(throwable.getMessage());
				sumbitCallback(false);
			}
			public void onSuccess(String result) {
				System.out.println(result);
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
				System.out.println(throwable.getMessage());
				leaderBoardCallback(false,throwable.getMessage());
			}
			public void onSuccess(String result) {
				System.out.println(result);
				leaderBoardCallback(true,result);
			}
		});
	}

	public static class JSONreceiver extends JavaScriptObject {
		protected JSONreceiver() {}
		public final native String getResult() /*-{
		    return this.result;
		}-*/;
	}
	
	@Override
	public void leaderBoardCallback(boolean success, String data) {
		newNotif("result " + data, notifpos1);
		super.leaderBoardCallback(success, data);
	}

}
