package game.client;

import game.Constants;
import game.SushiGame;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.backends.gwt.GwtApplication;
import com.badlogic.gdx.backends.gwt.GwtApplicationConfiguration;

public class GwtLauncher extends GwtApplication {
	@Override
	public GwtApplicationConfiguration getConfig () {
		GwtApplicationConfiguration cfg = new GwtApplicationConfiguration(Constants.screenw, Constants.screenh);
		return cfg;
	}
	
	@Override
	public ApplicationListener getApplicationListener () {
		return new SushiGame(new WebLeaderboard());
	}
}