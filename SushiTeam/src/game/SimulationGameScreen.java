package game;

import engine.GameScreen;
import engine.SimulationController;
import engine.SimulationRenderer;


public class SimulationGameScreen extends GameScreen{

	public SimulationGameScreen(SimulationController simController,
			SimulationRenderer simulationRenderer) {
		super(simController, simulationRenderer);
	}
	
	
	@Override
	public void render(float delta) {
		for(int i = 0 ;i < 100;i++){
			mSimController.update(mUpdateTime);
		}
		//mSimRenderer.render(delta);
		//System.out.println("=============== " + delta + "=====================");
	}

}
