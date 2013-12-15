package game.trigger;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.entity.RectArea;
import engine.trigger.PositionTrigger;
import game.SushiController;
import game.message.DestroyWall;
import game.scene.GameScene;


public class MapExit extends PositionTrigger{
	private GameScene scene;

	public MapExit(SimulationController sim,GameScene scene, Vector2 pos, Target tar) {
		super(sim, sim.registerEntity(new RectArea(SushiController.TILE_SIZE*3f,SushiController.TILE_SIZE*2),pos), tar);
		this.scene = scene;
	}

	@Override
	public void run() {
		scene.clear();
		scene.nextLvl();
		RectArea a = (RectArea) getArea();
		sim.sendMessage(new DestroyWall(a.getRect()));
	}

}
