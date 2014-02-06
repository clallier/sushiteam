package qilin.lonestars;

import engine.defines.EngineValues;
import game.constants.Constants;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.webkit.WebView;

import com.badlogic.gdx.math.Vector2;

public class AdView {
	enum adType {banner320x50, wall};
	
	WebView wv;
	adType type;
	
	public AdView(Activity activity, adType type) {
     	this.type = type;
     	wv = (WebView)activity.findViewById(R.id.web);
     	init();
	}

	@SuppressLint("SetJavaScriptEnabled")
	protected void init() {
		wv.getSettings().setJavaScriptEnabled(true);
		wv.setBackgroundColor(Color.TRANSPARENT);
		String key = getKey(type);
		loadData(type, key);
		
		Vector2 size = getSize(type); 
     	wv.getLayoutParams().width = (int) size.x;
		wv.getLayoutParams().height= (int) size.y;
		wv.bringToFront();
	}

	private String getKey(adType type) {
		String key = "";
		if(type == adType.banner320x50)
			key = Constants.adBanner;
		else
			key = Constants.adWall;
		return key;
	}

	protected String loadData(adType type, String key) {
		String html = "";
		if(EngineValues.adDebug) {
			html = "<html><body style='margin:0;padding:0;'> <img src='https://lh3.googleusercontent.com/-ChjaHNWsJXE/UcQ0n--jEKI/AAAAAAAACmc/DH7mYyrfMSE/s320/ad_test.png'/></body></html>";
			wv.loadData(html, "text/html", "utf-8");
		} 
		else if(type == adType.banner320x50) {
			html = "<html><body style='margin:0;padding:0;'> <script type='text/javascript' src='http://ad.leadboltads.net/show_app_ad.js?section_id="+key+"'></script></body></html>";
			wv.loadData(html, "text/html", "utf-8");
		}
		else if(type == adType.wall) {
			html = "http://ad.leadboltads.net/show_app_wall?section_id="+key;
			wv.loadUrl(html);
		}
		return html;
	}	

	protected Vector2 getSize(adType type) {
		Vector2 size = new Vector2();
		if(type == adType.banner320x50)
			size = new Vector2(320, 50);
		if(type == adType.wall)
			size = new Vector2(EngineValues.screenw, EngineValues.screenh);
		
		size.scl(EngineValues.viewportRatio);
		return size;
	}


	public void setVisibility(int visible) {
		if(wv != null)
			wv.setVisibility(visible);
	}

	public void setType(adType type) {
		this.type = type;
		init();
	}

}
