package game;
import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;
import com.badlogic.gdx.tools.imagepacker.TexturePacker2;

public class Main {
	public static void main(String[] args) {
		LwjglApplicationConfiguration cfg = new LwjglApplicationConfiguration();
		cfg.title = "SushiTeam";
		cfg.useGL20 = false;
		cfg.width = Constants.screenw;
		cfg.height = Constants.screenh;
		
		//TODO only in debug mode, in release use TexturePacker alone in order to generate the real texture pack
		//TODO take a list of images and give "game.atlas" texture atlas 
		//TODO https://code.google.com/p/libgdx-texturepacker-gui/
		String pathToPack = "bin/data/texture";//"../SushiTeam-android/assets/data/texture/";
		TexturePacker2.process(pathToPack, pathToPack, "game");
		TexturePacker2.process(pathToPack, "../SushiTeam-android/assets/data/atlas/", "game");

		new LwjglApplication(new SushiGame(new DesktopLeaderboard("")), cfg);
	}
}
