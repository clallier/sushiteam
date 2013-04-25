package game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.controllers.Controller;
import com.badlogic.gdx.controllers.Controllers;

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
//		for(Controller controller: Controllers.getControllers()) {
//			gameScreen.addListener(controller);
//		}

	}
}
