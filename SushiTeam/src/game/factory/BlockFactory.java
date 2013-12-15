package game.factory;

import engine.SimulationController;
import engine.entity.Entity;
import game.SushiController;
import game.constants.Constants.Block;
import game.entity.BarricadeWall;
import game.entity.Wall;

public class BlockFactory {
	
	/*None, Wall, Barricade, SpawnPoint, DropPoint*/
	public static Entity createBlock(Block c, SimulationController sim, int tileX, int tileY) {
		Entity e = null;

		// indestructible walls
		if(c == Block.Wall) {
			e = sim.createEntity(new Wall(), 
					tileX*SushiController.TILE_SIZE, 
					tileY*SushiController.TILE_SIZE);
			sim.addObstacle((Wall)e);
		} 
		
		
		// barricades
		else if(c == Block.Barricade) {
			e = sim.createEntity(new BarricadeWall(), 
					tileX*SushiController.TILE_SIZE, 
					tileY*SushiController.TILE_SIZE);
			sim.addObstacle((BarricadeWall)e); //TODO 
		}
		
		return e;
	}
}
