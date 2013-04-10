package game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;

import engine.GameScreen;
import engine.SimulationRenderer;

public class SushiGame extends Game {
	GameScreen gameScreen;
	
	@Override
	public void create() {
		gameScreen = new GameScreen(
				new SimulationControllerSushiTeam(),
				new SimulationRenderer()); 
		
		setScreen(gameScreen);
		
		Gdx.input.setInputProcessor(gameScreen.getInputProcessors());
		
		//Controllers.addListener(gameScreen.getListener());
	}
}
