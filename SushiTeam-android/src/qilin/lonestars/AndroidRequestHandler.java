package qilin.lonestars;

import qilin.lonestars.AdView.adType;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import engine.ad.AdsVisibility;
import engine.ad.IActivityRequestHandler;

@SuppressLint("HandlerLeak")
public class AndroidRequestHandler implements IActivityRequestHandler {
	AdView adView;
	
	public AndroidRequestHandler(AdView view) {
		this.adView = view;
	}
	
	@Override
	public void show(boolean isBanner) {
		 handler.sendEmptyMessage(isBanner ? AdsVisibility.SHOW_BANNER : AdsVisibility.SHOW_WALL);
	}
	
	@Override
	public void hide() {
		 handler.sendEmptyMessage(AdsVisibility.HIDE_ADS);
	}

	protected Handler handler = new Handler()
    {
        @Override
        public void handleMessage(Message msg) {
        	
        	if(adView == null)
        		return;
        	
            switch(msg.what) {
                case AdsVisibility.SHOW_BANNER:
                {
                	adView.setType(adType.banner320x50);
                    adView.setVisibility(View.VISIBLE);
                    break;
                }
                
                case AdsVisibility.SHOW_WALL:
                {
                	adView.setType(adType.wall);
                    adView.setVisibility(View.VISIBLE);
                    break;
                }
                
                case AdsVisibility.HIDE_ADS:
                {
                    adView.setVisibility(View.GONE);
                    break;
                }
            }
        }
    };
}
