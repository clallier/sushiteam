package game;
import com.badlogic.gdx.Graphics.DisplayMode;
import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;
import com.badlogic.gdx.tools.imagepacker.TexturePacker2;

import engine.Assets;

public class Main {
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		LwjglApplicationConfiguration cfg = new LwjglApplicationConfiguration();
		cfg.title = "SushiTeam";
		cfg.useGL20 = false;
		DisplayMode[] modeList = LwjglApplicationConfiguration.getDisplayModes();
		int l = modeList.length ; 
		if(l > 1 && !Constants.fullScreenDebug) {
			DisplayMode mode = modeList[l-1];
			cfg.width = mode.width;
			cfg.height = mode.height;
			cfg.fullscreen = true;
		}
		else {
			cfg.width = Constants.screenw;    
			cfg.height = Constants.screenh;
		}
		
		// only in debug mode, in release use TexturePacker alone in order to generate the real texture pack
		// take a list of images and give "game.atlas" texture atlas 
		// https://code.google.com/p/libgdx-texturepacker-gui/
		if(Constants.texturePackingDebug) {
			String pathToTextures = "../"+Constants.texturesPath;
			String pathToAtlasDesktop = "bin/data/Atlas";
			String pathToAtlasAndroid = "../SushiTeam-android/assets/data/atlas/";
			TexturePacker2.process(pathToTextures, pathToAtlasDesktop, Assets.atlasName);
			TexturePacker2.process(pathToTextures, pathToAtlasAndroid, Assets.atlasName);
		}

		new LwjglApplication(new SushiGame(new DesktopLeaderboard()), cfg);
	}
}
