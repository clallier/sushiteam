package game;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;

import engine.Assets;
import engine.GameScreen;
import engine.ILeaderboard;
import engine.SimulationRenderer;
import engine.defines.EngineValues;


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
		mAssets.loadSounds(Sounds.sounds);
		mAssets.loadMusics(Sounds.musics);
		
		if(Gdx.app.getType() == ApplicationType.Android || EngineValues.androidDebug){
			//Full screen
			EngineValues.screenh = Gdx.graphics.getHeight();
			EngineValues.screenw = Gdx.graphics.getWidth();
		}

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
