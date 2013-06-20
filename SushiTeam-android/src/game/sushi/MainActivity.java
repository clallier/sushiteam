package game.sushi;

import engine.ad.AdsVisibility;
import engine.ad.IActivityRequestHandler;
import game.SushiGame;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;

import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.math.Vector2;

@SuppressLint("HandlerLeak")
public class MainActivity extends AndroidApplication implements IActivityRequestHandler {
	protected AdView adView;
	protected SushiGame sushiGame;

	protected Handler handler = new Handler()
    {
        @Override
        public void handleMessage(Message msg) {
            switch(msg.what) {
                case AdsVisibility.SHOW_ADS:
                {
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
	
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // SushiGame
        sushiGame = new SushiGame(new AndroidLeaderboard(), this);
        
        // Window config
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, 
                        WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_FORCE_NOT_FULLSCREEN);

        super.onCreate(savedInstanceState);
        // SushiGame
        sushiGame = new SushiGame(new AndroidLeaderboard(), this);
        
        // Add layout into content view
        setContentView(R.layout.main);
        
        // Game view
        View gameView = initializeForView(sushiGame, false); //initialize(new SushiGame(new AndroidLeaderboard()), cfg);
        RelativeLayout layout = (RelativeLayout)findViewById(R.id.layout);
        layout.addView(gameView);
        
        // Ad view
        adView = new AdView(this, new Vector2(360, 40), "410995621");
    }

	@Override
	public void show(boolean show) {
		 handler.sendEmptyMessage(show ? AdsVisibility.SHOW_ADS : AdsVisibility.HIDE_ADS);
	}
}