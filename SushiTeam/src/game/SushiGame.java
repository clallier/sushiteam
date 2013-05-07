package game;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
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
		toLoad.put("data/snd/bullet.wav", 		Sound.class);
		toLoad.put("data/snd/laser.wav", 		Sound.class);
		toLoad.put("data/snd/rocketWave2.wav", 	Sound.class);
		toLoad.put("data/snd/RocketHit.wav", 	Sound.class);
		toLoad.put("data/snd/hit.wav", 			Sound.class);
		toLoad.put("data/snd/bash.wav", 		Sound.class);
		toLoad.put("data/snd/take.wav", 		Sound.class);
		toLoad.put("data/snd/drop.wav", 		Sound.class);
		toLoad.put("data/snd/flame.wav", 		Sound.class);
		toLoad.put("data/snd/zombi.wav", 		Sound.class);
		toLoad.put("data/snd/scan.wav", 		Sound.class);
		toLoad.put("data/snd/targetLost.wav", 	Sound.class);
		toLoad.put("data/snd/shotgun.wav", 		Sound.class);
		toLoad.put("data/snd/mainTheme.mp3", 	Music.class);
		toLoad.put("data/font/default.fnt", 	BitmapFont.class);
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
