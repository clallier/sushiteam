package game.sushi;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.webkit.WebView;

import com.badlogic.gdx.math.Vector2;

public class AdView {
	WebView wv;
	
	@SuppressLint("SetJavaScriptEnabled")
	public AdView(Activity activity, Vector2 size, String key) {
     	wv = (WebView)activity.findViewById(R.id.web);
		wv.getSettings().setJavaScriptEnabled(true);
		wv.setBackgroundColor(Color.TRANSPARENT);
		String html = "<html><body style='margin:0;padding:0;'> <script type='text/javascript' src='http://ad.leadboltads.net/show_app_ad.js?section_id="+key+"'></script></body></html>";
		wv.loadData(html, "text/html", "utf-8");
		wv.getLayoutParams().width = (int) size.x;
		wv.getLayoutParams().height= (int) size.y;
	}

	public void setVisibility(int visible) {
		if(wv != null)
			wv.setVisibility(visible);
	}

}
