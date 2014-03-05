package game.trigger;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.entity.RectArea;
import engine.trigger.PositionTrigger;
import game.SushiController;
import game.entity.Door;
import game.scene.GameScene;


public class MapExit extends PositionTrigger{
	
	private Door door;
	private GameScene scene;

	public MapExit(GameScene scene, Door door, Vector2 pos, Target tar) {
		super(new RectArea(SushiController.TILE_SIZE,SushiController.TILE_SIZE*3), pos, tar);
		this.door = door;
		this.scene = scene;
	}
	
	@Override    
	public void init(SimulationController sim) {
		super.init(sim);
	}

	@Override
	public boolean exec() {
		door.closeDoor();
		scene.transitionToNext();
		return true;
	}
}
