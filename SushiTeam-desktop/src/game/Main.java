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
		String pathToPack = "bin/data/atlas/";//"../SushiTeam-android/assets/data/texture/";
		TexturePacker2.process("../SushiTeam-android/assets/data/texture", "../SushiTeam-android/assets/data/texture/atlas/", "game");
		TexturePacker2.process("../SushiTeam-android/assets/data/texture",pathToPack, "game");
		new LwjglApplication(new SushiGame(), cfg);
	}
}
