package game.trigger;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.entity.RectArea;
import engine.trigger.PositionTrigger;
import game.SushiController;
import game.levels.Scenario;


public class MapExit extends PositionTrigger{

	public MapExit(SimulationController sim, Vector2 pos, Target tar) {
		super(sim, sim.registerEntity(new RectArea(SushiController.TILE_SIZE*3f,SushiController.TILE_SIZE*2),pos), tar);
	}

	@Override
	public void run() {
		Scenario.getNext();
	}

}
