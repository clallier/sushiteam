package game;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;

import engine.Assets;
import engine.GameScreen;
import engine.ILeaderboard;
import engine.SimulationRenderer;
import engine.ad.IActivityRequestHandler;
import engine.defines.EngineValues;
import game.constants.Constants;
import game.constants.Sounds;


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

		if(Gdx.app.getType() != ApplicationType.WebGL ){
			//Full screen
			EngineValues.screenh = Gdx.graphics.getHeight();
			EngineValues.screenw = Gdx.graphics.getWidth();
			EngineValues.viewportH = EngineValues.viewportW = Gdx.graphics.getHeight()/EngineValues.viewportRatio;
		}

		if(Constants.simulation){ //Simulates game at high speed to generate waves genomes
			gameScreen = new SimulationGameScreen(
					new SushiController(board, requestHandler),
					new SimulationRenderer(mAssets));
			Gdx.graphics.setVSync(false);
		}else{
			Gdx.graphics.setVSync(true);
			gameScreen = new GameScreen(
					new SushiController(board, requestHandler),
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
