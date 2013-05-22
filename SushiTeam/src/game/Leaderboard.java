package game;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Net.HttpMethods;
import com.badlogic.gdx.Net.HttpRequest;
import com.badlogic.gdx.Net.HttpResponse;
import com.badlogic.gdx.Net.HttpResponseListener;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.OrderedMap;

public abstract class Leaderboard implements ILeaderboard{
	static final String url = "http://qilinboard.appspot.com/scoreboard";
	Array<String> names ;
	Array<String> scores ;
	public static String nameValueSeparator = "=";
	public static String parameterSeparator = "&";
	public static String defaultEncoding = "UTF-8";

	protected abstract String encode(String content, String encoding);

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
	public void submitScore(String leaderboard, String name, int score) {
		HashMap<String,String> parameters = new HashMap<String, String>();
		parameters.put("game", "lonestars-"+leaderboard);
		parameters.put("name", name);
		parameters.put("score", ""+score);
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
				sumbitCallback(true);				
			}
		});
	}

	@Override
	public void sumbitCallback(boolean success) {
		// TODO Auto-generated method stub
	}

	@Override
	public void getLeaderboard(String leaderboard) {
		HashMap<String,String> parameters = new HashMap<String, String>();
		parameters.put("game", "lonestars-"+leaderboard);
		HttpRequest r = new HttpRequest(HttpMethods.GET);
		r.setUrl(url);
		r.setContent(convertHttpParameters(parameters));
		Gdx.net.sendHttpRequest(r, new HttpResponseListener() {
			@Override
			public void handleHttpResponse(HttpResponse arg0) {
				leaderBoardCallback(true, arg0.getResultAsString());

			}
			@Override
			public void failed(Throwable arg0) {
				leaderBoardCallback(false, arg0.getLocalizedMessage());
			}
		});
	}

	@Override
	public void leaderBoardCallback(boolean success, String data) {
		if(success){
//			String good = data.replaceAll("\0", "");
//			 good = good.replaceAll(" \" ", "");
//
//			int i = 0;
//			for (char c : good.toCharArray()) {
//				System.out.print(c+" " + i);
//				i++	;
//			}
//			i = 0;
//			System.out.println();
//			for (char c : good.toCharArray()) {
//				System.out.print(" " + i + ": ");
//				System.out.print((int) c);
//				i++;
//			}
//			System.out.println();
//
//			System.out.println(good);
//			scores = new Array<String>();
//			names = new Array<String>();
//			JsonReader reader = new JsonReader();
//			@SuppressWarnings("unchecked")
//			OrderedMap<String, Object> o = (OrderedMap<String, Object>) reader.parse(good);
//			if(o != null){
//				@SuppressWarnings("unchecked")
//				Array<OrderedMap<String, Object>> jsonArray = (Array<OrderedMap<String, Object>>) o.get("data");
//				if(jsonArray != null){
//					for (OrderedMap<String, Object> object : jsonArray) {
//						names.add((String) object.get("name"));
//						scores.add((String) object.get("score"));
//					}
//				}
//			}
		}else{
			System.err.println("error " + data);
		}
	}

	@Override
	public Array<String> getNames() {
		return names;
	}

	@Override
	public Array<String> getScores() {
		return scores;
	}
}
