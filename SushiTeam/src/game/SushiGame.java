package game;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

import engine.Assets;
import engine.GameScreen;
import engine.SimulationGameScreen;
import engine.SimulationRenderer;

public class SushiGame extends Game {
	Assets mAssets;
	GameScreen gameScreen;
	public static final boolean simulate = false;
	
	@Override
	public void create() {
		mAssets = new Assets();
		Map<String, Class<?>> toLoad = new HashMap<String, Class<?>>();
		toLoad.put("data/music/bullet.wav", Sound.class);
		toLoad.put("data/music/laser.wav", Sound.class);
		toLoad.put("data/music/rocket.wav", Sound.class);
		toLoad.put("data/music/rocket2.wav", Sound.class);
		toLoad.put("data/font/default.fnt", BitmapFont.class);
		mAssets.loadAll(toLoad, true);
		
		if(simulate){ //Simulates game at high speed to generate waves genomes
		gameScreen = new SimulationGameScreen(
				new SimulationControllerSushiTeam(),
				new SimulationRenderer(mAssets));
		}else{
			gameScreen = new GameScreen(
					new SimulationControllerSushiTeam(),
					new SimulationRenderer(mAssets));

		}
		setScreen(gameScreen);
		Gdx.graphics.setVSync(false);
		Gdx.input.setInputProcessor(gameScreen.getInputProcessors());

	}
	
	@Override
	public void dispose() {
		super.dispose();
		gameScreen.dispose();
	}
}
