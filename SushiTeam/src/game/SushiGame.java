package game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;

import engine.GameScreen;
import engine.SimulationGameScreen;
import engine.SimulationRenderer;

public class SushiGame extends Game {
	GameScreen gameScreen;
	public static final boolean simulate = false;
	@Override
	public void create() {
		if(simulate){ //Simulates game at high speed to generate waves genomes
		gameScreen = new SimulationGameScreen(
				new SimulationControllerSushiTeam(),
				new SimulationRenderer());
		}else{
			gameScreen = new GameScreen(
					new SimulationControllerSushiTeam(),
					new SimulationRenderer());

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
