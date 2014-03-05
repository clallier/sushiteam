package game.trigger;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.entity.RectArea;
import engine.trigger.PositionTrigger;
import game.SushiController;
import game.entity.Door;
import game.levels.GameLevel;
import game.scene.GameScene;


public class MapEnter extends PositionTrigger{
	private GameScene scene;
	public GameLevel current = null;
	private Door door;
	
	public MapEnter(GameScene scene, Door door, Vector2 pos, Target tar) {
		super(new RectArea(SushiController.TILE_SIZE,SushiController.TILE_SIZE*3), pos, tar);
		this.scene = scene;
		this.door = door;
		current = scene.getCurrentLevel();
	}
	
	@Override
	public void init(SimulationController sim) {
		super.init(sim);
	}

	@Override
	public boolean exec() {
		scene.startLevel();
		door.closeDoor();
		return true;
	}
}
