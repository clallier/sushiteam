package game.sushi;

import game.SushiGame;
import game.sushi.AdView.adType;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;

import com.badlogic.gdx.backends.android.AndroidApplication;

public class MainActivity extends AndroidApplication {
	protected AdView adView;
	protected SushiGame sushiGame;
	
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Window config
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, 
                        WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_FORCE_NOT_FULLSCREEN);

        super.onCreate(savedInstanceState);
        
        // Add layout into content view
        setContentView(R.layout.main);
        

        // Ad view
        adView = new AdView(this, adType.wall);
        
        // SushiGame
        sushiGame = new SushiGame(new AndroidLeaderboard(), new AndroidRequestHandler(adView));
        
        // Game view
        View gameView = initializeForView(sushiGame, false);
        RelativeLayout layout = (RelativeLayout)findViewById(R.id.layout);
        layout.addView(gameView);
    }
}