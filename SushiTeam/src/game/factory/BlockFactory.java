package game.factory;

import engine.SimulationController;
import engine.entity.Entity;
import game.SushiController;
import game.constants.Constants.Block;
import game.constants.Constants.Environment;
import game.entity.BarricadeWall;
import game.entity.Cryotube;
import game.entity.Door;
import game.entity.Tunnel;
import game.entity.Wall;
import game.entity.Water;
import game.entity.mobs.NoredCore;
import game.entity.mobs.NoredLauncher;
import game.entity.mobs.NoredNode;
import game.entity.mobs.NoredTerminal;

public class BlockFactory {
	
	/*None, Wall, Barricade, SpawnPoint, DropPoint, NextMap*/
	public static Entity createBlock(Block c, SimulationController sim, int tileX, int tileY, String neighbors, Environment environment) {
		Entity e = null;
		float s = SushiController.TILE_SIZE;
		
		// external walls 16*32
		if(c == Block.Wall) {
			e = sim.registerEntity(new Wall(neighbors, environment), 
					tileX*s + s/2, 
					tileY*s + s/2);
			sim.addObstacle((Wall)e);
		}
		

		// Water
		else if(c == Block.Water) {
			// System.out.println(neighbors);
			e = sim.registerEntity(new Water(neighbors, environment), 
					tileX*s + s/2, 
					tileY*s + s/2);
			sim.addObstacle((Water)e); 
		}
		
		// barricades 16*16
		else if(c == Block.Barricade) {
			e = sim.registerEntity(new BarricadeWall(), 
					tileX*s + s/2, 
					tileY*s + s/2);
			sim.addObstacle((BarricadeWall)e); //TODO 
		}
		
		// NextMap 16*32
		else if(c == Block.OutDoor) {
			e = sim.registerEntity(new Door(true), 
					tileX*s + s/2, 
					tileY*s + s/2);
			sim.addObstacle((Door)e);
		}
		
		else if(c == Block.InDoor) {
			e = sim.registerEntity(new Door(false), 
					tileX*s + s/2, 
					tileY*s + s/2);
			sim.addObstacle((Door)e);
		} 
		
		else if(c == Block.Cryotube) {
			e = sim.registerEntity(new Cryotube(), 
					tileX*s + s/2, 
					tileY*s + s/2);
		}
		
		else if(c == Block.NoredCore) {
			e = sim.registerEntity(new NoredCore(), 
					tileX*s + s/2, 
					tileY*s + s/2);
		}
		
		else if(c == Block.NoredLauncher) {
			e = sim.registerEntity(new NoredLauncher(), 
					tileX*s + s/2, 
					tileY*s + s/2);
		}
		
		
		else if(c == Block.NoredNode) {
			e = sim.registerEntity(new NoredNode(), 
					tileX*s + s/2, 
					tileY*s + s/2);
		}
		
		else if(c == Block.NoredTerminal) {
			e = sim.registerEntity(new NoredTerminal(), 
					tileX*s + s/2, 
					tileY*s + s/2);
		}
		else if(c == Block.Tunnel) {
			e = sim.registerEntity(new Tunnel(), 
					tileX*s + s/2, 
					tileY*s + s/2);
		}
		
		return e;
	}
}
