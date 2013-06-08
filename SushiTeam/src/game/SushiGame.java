package game;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

import engine.Assets;
import engine.GameScreen;
import engine.ILeaderboard;
import engine.SimulationRenderer;

public class SushiGame extends Game {
	Assets mAssets;
	GameScreen gameScreen;
	ILeaderboard board;

	public SushiGame(ILeaderboard board){
		super();
		this.board = board;
	}
	
	@Override
	public void create() {
		mAssets = new Assets();
		
		if(Gdx.app.getType() == ApplicationType.Android){
			//Full screen
			Constants.screenh = Gdx.graphics.getHeight();
			Constants.screenw = Gdx.graphics.getWidth();
		}
		
		Map<String, Class<?>> toLoad = new HashMap<String, Class<?>>();
		for (String s : Sounds.sounds) {
			toLoad.put(Sounds.soundDir+s, Sound.class);
		}
		for (String s : Sounds.musics) {
			toLoad.put(Sounds.musicDir+s, Music.class);
		}
		toLoad.put("data/font/default.fnt", 	BitmapFont.class);
		mAssets.loadAll(toLoad, true);
		


		if(Constants.simulation){ //Simulates game at high speed to generate waves genomes
			gameScreen = new SimulationGameScreen(
					new SimulationControllerSushiTeam(board),
					new SimulationRenderer(mAssets));
			Gdx.graphics.setVSync(false);
		}else{
			gameScreen = new GameScreen(
					new SimulationControllerSushiTeam(board),
					new SimulationRenderer(mAssets));

		}
		setScreen(gameScreen);

		Gdx.input.setInputProcessor(gameScreen.getInputProcessors());

	}

	@Override
	public void dispose() {
		super.dispose();
		gameScreen.dispose();
	}
}
