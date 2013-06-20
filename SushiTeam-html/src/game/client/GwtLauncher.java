package game.client;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.backends.gwt.GwtApplication;
import com.badlogic.gdx.backends.gwt.GwtApplicationConfiguration;

import engine.ad.DesktopRequestHandler;
import engine.defines.EngineValues;
import game.SushiGame;

public class GwtLauncher extends GwtApplication {
	@Override
	public GwtApplicationConfiguration getConfig () {
		GwtApplicationConfiguration cfg = new GwtApplicationConfiguration(EngineValues.screenw, EngineValues.screenh);
		return cfg;
	}
	
	@Override
	public ApplicationListener getApplicationListener () {
		return new SushiGame(new WebLeaderboard(), new DesktopRequestHandler());
	}
}