package game.client;

import game.ILeaderboard;
import game.Leaderboard;

import com.google.gwt.core.client.JavaScriptObject;
import com.google.gwt.core.client.JsArray;
import com.google.gwt.http.client.URL;

public class WebLeaderboard extends Leaderboard {

	
	private int jsonRequestId = 0;

	@Override
	protected String encode(String content, String encoding) {
		return URL.encode(content);
	}

	@Override
	public void getLeaderboard(String leaderboard) {
		System.out.println("======loltest");
		String r = url+"?game=lonestars-"+leaderboard;
		r = encode(r, "utf-8");
		getJson(jsonRequestId++,r,this);
	}

	@Override
	public void leaderBoardCallback(boolean success, String data) {
		newNotif("result " + data, notifpos1);
		super.leaderBoardCallback(success, data);
	}

	 /**
	   * Make call to remote server.
	   */
	  public native static void getJson(int requestId, String url,
	      ILeaderboard handler) /*-{
	   var callback = "callback" + requestId;

	   // [1] Create a script element.
	   var script = document.createElement("script");
	   script.setAttribute("src", url+callback);
	   script.setAttribute("type", "text/javascript");

	   // [2] Define the callback function on the window object.
	   window[callback] = function(jsonObj) {
	   // [3]
	     handler.@game.client.WebLeaderboard::handleJsonResponse(Lcom/google/gwt/core/client/JavaScriptObject;)(jsonObj);
	     window[callback + "done"] = true;
	   }

	   // [4] JSON download has 1-second timeout.
	   setTimeout(function() {
	     if (!window[callback + "done"]) {
	       handler.@game.client.WebLeaderboard::handleJsonResponse(Lcom/google/gwt/core/client/JavaScriptObject;)(null);
	     }

	     // [5] Cleanup. Remove script and callback elements.
	     document.body.removeChild(script);
	     delete window[callback];
	     delete window[callback + "done"];
	   }, 1000);

	   // [6] Attach the script element to the document body.
	   document.body.appendChild(script);
	  }-*/;
	  
	  /**
	   * Convert the string of JSON into JavaScript object.
	   */
	  /**
	   * Cast JavaScriptObject as JsArray of StockData.
	   */
	  private final native JsArray<String> convert(JavaScriptObject jso) /*-{
	    return jso;
	  }-*/;
	  
	  /**
	   * Handle the response to the request for stock data from a remote server.
	   */
	  public void handleJsonResponse(JavaScriptObject jso) {
	    if (jso == null) {
	      System.out.println("Couldn't retrieve JSON");
	      return;
	    }

	    updateTable(convert(jso));

	  }


}
