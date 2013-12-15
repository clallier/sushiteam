package game.scene;

import java.util.ArrayList;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.entity.Entity;
import engine.entity.RectArea;
import engine.scene.Scene;
import engine.trigger.PositionTrigger;
import engine.trigger.PositionTrigger.Target;
import game.behavior.Heatmap.GridCoord;

public class Map extends Scene{

	private GridCoord pos;
	private ArrayList<GridCoord> out;
	private SimulationController sim;
	
	public Map(SimulationController c,Object mapInfo,GridCoord position,GridCoord in,ArrayList<GridCoord> out) {
		super(c);
		this.sim = c;
		this.out = out;
		this.pos = position;
	}

	@Override
	public void onStart(Vector2 pos) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onPause() {
		// TODO Auto-generated method stub

	}

	@Override
	public void onResume() {
		// TODO Auto-generated method stub

	}

	@Override
	public void onStop() {
		// TODO Auto-generated method stub

	}

	@Override
	public void onUpdate(float dt) {
		// TODO Auto-generated method stub

	}

	public void mapCleared(){
		for ( GridCoord c  : out) {
			MapSwitchTrigger s = new MapSwitchTrigger(c, sim, new RectArea(3, 3), Target.ALLY);
		}
	}

	public WorldMap getWorldMap(){
		return null;
	}
	
	public class MapSwitchTrigger extends PositionTrigger{
		
		private GridCoord to;

		public MapSwitchTrigger(GridCoord c,SimulationController sim,Entity area,Target tar){
			super(sim, area, tar);
			this.to = c;
		}

		@Override
		public void run() {
			getWorldMap().getMap(to);
		}
		
	}
	
}
