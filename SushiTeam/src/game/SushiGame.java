package game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;

import engine.Assets;
import engine.GameScreen;
import engine.ILeaderboard;
import engine.SimulationController;
import engine.SimulationRenderer;
import engine.ad.IActivityRequestHandler;
import engine.defines.EngineValues;


public class SushiGame extends Game {
	Assets mAssets;
	GameScreen gameScreen;
	ILeaderboard board;
	IActivityRequestHandler requestHandler;


	
	public SushiGame(ILeaderboard board, IActivityRequestHandler handler){
		super();
		this.board = board;
        requestHandler = handler;
	}
	
	@Override
	public void create() {
		mAssets = new Assets();
		mAssets.loadSounds(Sounds.sounds);
		mAssets.loadMusics(Sounds.musics);

		if(SimulationController.isMobileDevice()){
			//Full screen
			EngineValues.screenh = Gdx.graphics.getHeight();
			EngineValues.screenw = Gdx.graphics.getWidth();
			EngineValues.viewportH = EngineValues.viewportW = Gdx.graphics.getWidth()/EngineValues.viewportRatio;

			Constants.worldw = EngineValues.viewportW/EngineValues.bodyScale +10;
			Constants.worldh = EngineValues.viewportH/EngineValues.bodyScale ;
		}

		if(Constants.simulation){ //Simulates game at high speed to generate waves genomes
			gameScreen = new SimulationGameScreen(
					new SimulationControllerSushiTeam(board, requestHandler),
					new SimulationRenderer(mAssets));
			Gdx.graphics.setVSync(false);
		}else{
			Gdx.graphics.setVSync(true);
			gameScreen = new GameScreen(
					new SimulationControllerSushiTeam(board, requestHandler),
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
