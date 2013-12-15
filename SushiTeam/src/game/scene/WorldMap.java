package game.scene;

import engine.tileMap.ArrayGrid;
import game.behavior.Heatmap.GridCoord;

public class WorldMap {

	ArrayGrid<Object> map ;
	
	public WorldMap(int w,int h){
		map = new ArrayGrid<Object>(w, h);
	}
	
	public void Init(){
		
	}
	
	public Object getMap(GridCoord c){
		return map.get(c.line, c.col);
	}
	
	
	
}
