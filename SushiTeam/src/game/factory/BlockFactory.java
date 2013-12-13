package game.factory;

import engine.entity.Entity;
import game.constants.Constants.Block;
import game.entity.BarricadeWall;

public class BlockFactory {
	
	/*None, Wall, Barricade, SpawnPoint, DropPoint*/
	public static Entity createBlock(Block c) {
		if(c == Block.Wall) 
			return new BarricadeWall(); //TODO indestructible wall
		else if(c == Block.Barricade)
			return new BarricadeWall();
		else return null;
	}
}
