package game.trigger;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.entity.RectArea;
import engine.trigger.PositionTrigger;
import game.SushiController;
import game.levels.GameLevel;
import game.scene.GameScene;


public class MapExit extends PositionTrigger{
	private GameScene scene;
	public GameLevel current = null;
	public MapExit(GameScene scene, Vector2 pos, Target tar) {
		super(new RectArea(SushiController.TILE_SIZE,SushiController.TILE_SIZE), pos, tar);
		this.scene = scene;
		current = scene.getCurrentLevel();
	}
	
	@Override    
	public void init(SimulationController sim) {
		super.init(sim);
	}

	@Override
	public void exec() {
		this.scene.nextLvl(current);
	}

	@Override
	public void run() {
		super.run();
	}
	
}
