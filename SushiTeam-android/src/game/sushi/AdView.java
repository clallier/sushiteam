package game.sushi;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.webkit.WebView;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;

import engine.defines.EngineValues;

public class AdView {
	WebView wv;
	enum adType {banner320x50, wall};
	
	@SuppressLint("SetJavaScriptEnabled")
	public AdView(Activity activity, adType type, String key) {
     	wv = (WebView)activity.findViewById(R.id.web);
		
     	Vector2 size = getSize(type);
     	wv.getLayoutParams().width = (int) size.x;
		wv.getLayoutParams().height= (int) size.y;
		wv.getSettings().setJavaScriptEnabled(true);
		wv.setBackgroundColor(Color.TRANSPARENT);
		String html = getAd(type, key);
		wv.loadData(html, "text/html", "utf-8");
		wv.bringToFront();
	}

	protected String getAd(adType type, String key) {
		String html = "";
		if(EngineValues.adDebug)
			html = "<html><body style='margin:0;padding:0;'> <img src='https://lh3.googleusercontent.com/-ChjaHNWsJXE/UcQ0n--jEKI/AAAAAAAACmc/DH7mYyrfMSE/s320/ad_test.png'/></body></html>";
		else if(type == adType.banner320x50)
			html = "<html><body style='margin:0;padding:0;'> <script type='text/javascript' src='http://ad.leadboltads.net/show_app_ad.js?section_id="+key+"'></script></body></html>";
		else if(type == adType.wall)
			html = "http://ad.leadboltads.net/show_app_wall?section_id="+key;
		return html;
	}	

	protected Vector2 getSize(adType type) {
		Vector2 size = new Vector2();
		if(type == adType.banner320x50)
			size = new Vector2(320, 50);
		if(type == adType.wall)
			size = new Vector2(Gdx.graphics.getWidth()*EngineValues.viewportRatio, Gdx.graphics.getHeight()*EngineValues.viewportRatio);
		return size;
	}


	public void setVisibility(int visible) {
		if(wv != null)
			wv.setVisibility(visible);
	}

}
