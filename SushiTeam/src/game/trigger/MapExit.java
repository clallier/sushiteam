package game.trigger;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.entity.RectArea;
import engine.trigger.PositionTrigger;
import game.SushiController;
import game.scene.GameScene;


public class MapExit extends PositionTrigger{
	private GameScene scene;

	public MapExit(GameScene scene, Vector2 pos, Target tar) {
		super(new RectArea(SushiController.TILE_SIZE*2f,SushiController.TILE_SIZE*1), pos, tar);
		this.scene = scene;
	}
	
	@Override    
	public void init(SimulationController sim) {
		super.init(sim);
	}

	@Override
	public void exec() {
		this.scene.nextLvl();
	}

}
