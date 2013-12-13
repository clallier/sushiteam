package game.client;

import engine.IPlayerScore;
import engine.defines.EngineValues;
import game.Leaderboard;
import game.constants.Constants;

import com.google.gwt.http.client.URL;
import com.google.gwt.jsonp.client.JsonpRequestBuilder;
import com.google.gwt.user.client.rpc.AsyncCallback;

public class WebLeaderboard extends Leaderboard implements KongregateAPI {

	@Override
	protected String encode(String content, String encoding) {
		return URL.encode(content);
	}
	
	@Override
	public void submitScore(String leaderboard, IPlayerScore p) {
		String r = url+"?game="+leaderboard+"&type=post&name="+p.getName()+"&score="+p.getScore()+"&comboTime="+p.getMaxComboTime()+"&time="+p.getTime()+"&level="+p.getLvl();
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
		String r = url+"?game="+leaderboard;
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

	@Override
	public void submitStat(int score,int wave,int time,int combo,int nbp) {
		if(EngineValues.KongregateAPI)
			send(score, wave, time, combo,nbp);
	}

	public native void send(int score,int wave,int time,int combo,int nbp)/*-{
		var sc = "MaxScore";
 		$wnd.parent.kongregate.stats.submit(sc.concat(nbp).concat("p"),score);
 		$wnd.parent.kongregate.stats.submit("MaxWave",wave);
 		$wnd.parent.kongregate.stats.submit("TimeSurvived",time);
 		$wnd.parent.kongregate.stats.submit("MaxCombo",combo);
	}-*/;

	@Override
	public String leaderboardName() {
		return Constants.leaderBoardNameDesktop;
	}

}
