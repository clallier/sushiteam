package game;
import com.badlogic.gdx.Graphics.DisplayMode;
import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;

import engine.PackerBoy;
import engine.ad.DesktopRequestHandler;
import engine.defines.EngineValues;

public class Main {
	
	public static void main(String[] args) {
		LwjglApplicationConfiguration cfg = new LwjglApplicationConfiguration();
		cfg.title = "SushiTeam";
		cfg.useGL20 = true;
		DisplayMode[] modeList = LwjglApplicationConfiguration.getDisplayModes();
		int l = modeList.length; 
		if(l > 1 && !EngineValues.fullScreenDebug) {
			DisplayMode mode = modeList[l-1];
			cfg.width = mode.width;
			cfg.height = mode.height;
			cfg.fullscreen = true;
		}
		else {
			cfg.width = EngineValues.screenw;    
			cfg.height = EngineValues.screenh;
		}
		
		// texture packer 
		if(EngineValues.texturePackingDebug)
			PackerBoy.packTo("../SushiTeam-android/assets/data/atlas/");

		new LwjglApplication(new SushiGame(new DesktopLeaderboard(), new DesktopRequestHandler()), cfg);
	}
}
