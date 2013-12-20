package game.factory;

import engine.SimulationController;
import engine.entity.Entity;
import game.SushiController;
import game.constants.Constants.Block;
import game.entity.BarricadeWall;
import game.entity.ObstacleWall;
import game.entity.Wall;

public class BlockFactory {
	
	/*None, Wall, Barricade, SpawnPoint, DropPoint, NextMap*/
	public static Entity createBlock(Block c, SimulationController sim, int tileX, int tileY) {
		Entity e = null;

		// external walls 16*32
		if(c == Block.Wall) {
			e = sim.registerEntity(new Wall(), 
					tileX*SushiController.TILE_SIZE+SushiController.TILE_SIZE/2, 
					tileY*SushiController.TILE_SIZE+SushiController.TILE_SIZE/2);
			sim.addObstacle((Wall)e);
		}
		

		// Obstacles 16*16
		else if(c == Block.Obstacle) {
			e = sim.registerEntity(new ObstacleWall(), 
					tileX*SushiController.TILE_SIZE+SushiController.TILE_SIZE/2, 
					tileY*SushiController.TILE_SIZE+SushiController.TILE_SIZE/2);
			sim.addObstacle((ObstacleWall)e); 
		}
		
		// barricades 16*16
		else if(c == Block.Barricade) {
			e = sim.registerEntity(new BarricadeWall(), 
					tileX*SushiController.TILE_SIZE+SushiController.TILE_SIZE/2, 
					tileY*SushiController.TILE_SIZE+SushiController.TILE_SIZE/2);
			sim.addObstacle((BarricadeWall)e); //TODO 
		}
		
		// NextMap 16*32
		else if(c == Block.NextLevel) {
			e = sim.registerEntity(new Wall(), 
					tileX*SushiController.TILE_SIZE, 
					tileY*SushiController.TILE_SIZE);
			sim.addObstacle((Wall)e);
		}
		
		return e;
	}
}
