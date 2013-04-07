package game;

import engine.SimulationController;
import game.behavior.WallRenderer;
import game.entity.Wall;

public class SimulationControllerSushiTeam extends SimulationController {

	@Override
	public void init(String file) throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		

		for(int i=0; i<10; ++i) {
			for(int j=0; j<10; ++j) {
				if((i==0 || i == 10) && (j==0 || j == 10)) {
					Wall w = createEntity(Wall.class.getName(), i, j);
					w.createBehavior(WallRenderer.class.getName());
				}
			}
		}
	}

}
