package game.sushi;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.webkit.WebView;

import com.badlogic.gdx.math.Vector2;

import engine.defines.EngineValues;

public class AdView {
	WebView wv;
	
	@SuppressLint("SetJavaScriptEnabled")
	public AdView(Activity activity, Vector2 size, String key) {
     	wv = (WebView)activity.findViewById(R.id.web);
		wv.getLayoutParams().width = (int) size.x;
		wv.getLayoutParams().height= (int) size.y;
		wv.getSettings().setJavaScriptEnabled(true);
		wv.setBackgroundColor(Color.TRANSPARENT);
		String html = getAd(key);
		wv.loadData(html, "text/html", "utf-8");
		wv.bringToFront();
	}

	protected String getAd(String key) {
		String html;
		if(EngineValues.adDebug)
			html = "<html><body style='margin:0;padding:0;'> <img src='https://lh3.googleusercontent.com/-ChjaHNWsJXE/UcQ0n--jEKI/AAAAAAAACmc/DH7mYyrfMSE/s320/ad_test.png'/></body></html>";
		else 
			html = "<html><body style='margin:0;padding:0;'> <script type='text/javascript' src='http://ad.leadboltads.net/show_app_ad.js?section_id="+key+"'></script></body></html>";
		return html;
	}

	public void setVisibility(int visible) {
		if(wv != null)
			wv.setVisibility(visible);
	}

}
