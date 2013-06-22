package game;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Net.HttpMethods;
import com.badlogic.gdx.Net.HttpRequest;
import com.badlogic.gdx.Net.HttpResponse;
import com.badlogic.gdx.Net.HttpResponseListener;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.OrderedMap;

import engine.ILeaderboard;
import engine.IPlayerScore;
import engine.SimulationController;
import engine.entity.Entity;

public abstract class Leaderboard implements ILeaderboard{
	//protected static final String url = "http://localhost:8888/scoreboard";

	protected static final String url = Constants.leaderBoardServer;
	//protected static final String url = "http://qilinboard.appspot.com/scoreboard";

	Array<IPlayerScore> scores;
	public static String nameValueSeparator = "=";
	public static String parameterSeparator = "&";
	public static String defaultEncoding = "UTF-8";
	public Vector2 notifpos = new Vector2(40,40);
	public Vector2 notifpos2 = new Vector2(0,20);
	public Vector2 notifpos1 = new Vector2(0,0);


	protected abstract String encode(String content, String encoding);

	public void init(SimulationController sim){
	}

	public  String convertHttpParameters (Map<String, String> parameters) {
		Set<String> keySet = parameters.keySet();
		StringBuffer convertedParameters = new StringBuffer();
		for (String name : keySet) {
			convertedParameters.append(encode(name, defaultEncoding));
			convertedParameters.append(nameValueSeparator);
			convertedParameters.append(encode(parameters.get(name), defaultEncoding));
			convertedParameters.append(parameterSeparator);
		}
		if (convertedParameters.length() > 0) convertedParameters.deleteCharAt(convertedParameters.length() - 1);
		return convertedParameters.toString();
	}

	@Override
	public void submitScore(final String leaderboard, final IPlayerScore player) {
		if(!Constants.hard)
			return;

		new Thread(new Runnable() {
			@Override
			public void run() {
				HashMap<String,String> parameters = new HashMap<String, String>();
				parameters.put("game", leaderboard);
				parameters.put("name", player.getName());
				parameters.put("score", ""+ player.getScore());
				parameters.put("comboTime", ""+ player.getMaxComboTime());
				parameters.put("time", ""+ player.getTime());
				parameters.put("level", ""+ player.getLvl());

				HttpRequest r = new HttpRequest(HttpMethods.POST);
				r.setUrl(url);
				r.setContent(convertHttpParameters(parameters));
				Gdx.net.sendHttpRequest(r, new HttpResponseListener() {
					@Override
					public void handleHttpResponse(HttpResponse arg0) {
						sumbitCallback(true);
					}

					@Override
					public void failed(Throwable arg0) {	
						sumbitCallback(false);				
					}
				});				
			}
		}).start();
		
	}			
	Entity n;
	public void newNotif(String s, Vector2 pos){
		//n = sim.createEntity(new Notification(s,false), (int)(pos.x),  (int)(pos.y));
	}

	@Override
	public void sumbitCallback(boolean success) {
		if(success){
			//newNotif("Score submited",notifpos);
		}else{
			//newNotif("failed to submit score",notifpos);
		}
	}

	@Override
	public void getLeaderboard(final String leaderboard) {
		new Thread(new Runnable() {
			
			@Override
			public void run() {
				HashMap<String,String> parameters = new HashMap<String, String>();
				parameters.put("game", leaderboard);
				HttpRequest r = new HttpRequest(HttpMethods.GET);
				r.setUrl(url);
				r.setContent(convertHttpParameters(parameters));
				newNotif("request " + r.getUrl() + r.getContent(), notifpos2);
				Gdx.net.sendHttpRequest(r, new HttpResponseListener() {
					@Override
					public void handleHttpResponse(HttpResponse arg0) {
						System.out.println("result status code" + arg0.getStatus().getStatusCode());
						leaderBoardCallback(true, arg0.getResultAsString());
					}
					@Override
					public void failed(Throwable arg0) {
						leaderBoardCallback(false, arg0.getLocalizedMessage());
					}
				});				
			}
		}).start();
		
	}

	@Override
	public void leaderBoardCallback(boolean success, String data) {
		if(success){
			//hnewNotif(data,notifpos2);
			scores = new Array<IPlayerScore>();
			JsonReader reader = new JsonReader();
			@SuppressWarnings("unchecked")
			OrderedMap<String, Object> o = (OrderedMap<String, Object>) reader.parse(data);
			if(o != null){
				@SuppressWarnings("unchecked")
				Array<OrderedMap<String, Object>> jsonArray = (Array<OrderedMap<String, Object>>) o.get("data");
				if(jsonArray != null){
					for (OrderedMap<String, Object> object : jsonArray) {
						PlayerScore p = new PlayerScore();
						p.read(object);
						scores.add(p);
					}
				}
			}
		}else{
			//newNotif("error loading scores \n" + data,notifpos);
		}
	}
	
	@Override
	public Array<IPlayerScore> getScores() {
		return scores;
	}

}
