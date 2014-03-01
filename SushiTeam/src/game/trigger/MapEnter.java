package game.trigger;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.entity.RectArea;
import engine.trigger.PositionTrigger;
import game.SushiController;
import game.levels.GameLevel;
import game.scene.GameScene;


public class MapEnter extends PositionTrigger{
	private GameScene scene;
	public GameLevel current = null;
	
	public MapEnter(GameScene scene, Vector2 pos, Target tar) {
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
		
	}
}
