package game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.controllers.Controllers;

import engine.GameScreen;

public class SushiGame extends Game {
	GameScreen gameScreen;
	
	@Override
	public void create() {
		gameScreen = new GameScreen(new SimulationControllerSushiTeam()); 
		setScreen(gameScreen);
		
		Gdx.input.setInputProcessor(gameScreen.getInputProcessors());
		
		//Controllers.addListener(gameScreen.getListener());
	}
}
