package game.sushi;

import game.Constants;
import game.SushiGame;
import android.os.Bundle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.backends.android.AndroidApplicationConfiguration;

public class MainActivity extends AndroidApplication {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        AndroidApplicationConfiguration cfg = new AndroidApplicationConfiguration();
        cfg.useGL20 = false;
        Constants.screenh = Gdx.graphics.getHeight();
        Constants.screenw = Gdx.graphics.getWidth();
        initialize(new SushiGame(), cfg);
    }
}