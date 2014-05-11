package game.entity;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.SimulationController;
import engine.behavior.BackgroundRenderer;
import engine.defines.EngineValues;
import engine.entity.Entity;
import engine.tileMap.ArrayGrid;
import game.SushiController;
import game.behavior.HeatActor;
import game.behavior.Heatmap;
import game.behavior.LightMap;
import game.constants.Constants.Block;
import game.constants.Constants.Environment;
import game.entity.mobs.Nored;
import game.entity.mobs.NoredCore;
import game.factory.BlockFactory;

public class SimulationMap extends Entity {

	ArrayGrid<Integer> currentMap;
	public int w ;
	public int h;
	private Heatmap heatmap;
	private LightMap lightmap;
	private Environment environment;
	private Array<Nored> noredParts;

	public Heatmap getHeatMap() {
		return heatmap;
	}

	public LightMap getLightmap() {
		return lightmap;
	}
	
	public ArrayGrid<Integer> getCurrentMap() {
		return currentMap;
	}

	public SimulationMap(ArrayGrid<Integer> map, Environment environment) {
		this.currentMap = map;
		this.w = map.getWidth();
		this.h = map.getHeight();
		this.environment = environment;
		noredParts = new Array<Nored>();

	}

	@Override
	protected void initFixture() {
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(mSimController.WORLD_W, mSimController.WORLD_H); //in pix
	}
	
	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
	}

	@Override
	protected void initActions() {
		int lightScale = 8;
		heatmap = (Heatmap) createBehavior(new Heatmap(w, h, SushiController.TILE_SIZE));
		mSimController.setWorld(this);
		if(EngineValues.awesomeLight)
			lightmap = (LightMap) createBehavior(new LightMap(mSimController.TILE_W*lightScale, mSimController.TILE_H*lightScale, SushiController.TILE_SIZE/lightScale));
		setSize(w*SushiController.TILE_SIZE, h*SushiController.TILE_SIZE);
		float w = getSize().x;
		float h = getSize().y;
		setPosition(new Vector2(w/2,h/2));
		BackgroundRenderer r = (BackgroundRenderer)setRenderer(new BackgroundRenderer());
		r.setMap(currentMap, environment);
		generateBlocs();
		generateLimits(w, h);
		connectNored();
	}

	private void connectNored() {
		
		// find core
		NoredCore core = null;
		
		for(Nored e : noredParts) {
			if(e instanceof NoredCore) {
				int i = noredParts.indexOf(e, true);
				core = (NoredCore) noredParts.removeIndex(i);
				break;
			}
		}
		
		// connect all neigbors recursivly 
		Array<Nored> current = new Array<Nored>();
		current.add(core);
		
		while (noredParts.size > 0) {
			for(Nored c: current) {
				for(Nored e : noredParts) {
					if(c.isNeighbor(e)) {
						c.setNext(e);
						current.add(e);
					}
				}
				current.removeValue(c, true);
				noredParts.removeAll(current, true);
			}
		}
	}

	protected void generateLimits(float w, float h) {
		ExtWall wall = (ExtWall) mSimController.registerEntity(new ExtWall(), 0, 0);
		wall.setSize(w, 2);
		wall.setPosition(new Vector2(w/2,h+2));

		wall = (ExtWall) mSimController.registerEntity(new ExtWall(), 0, 0);
		wall.setPosition(new Vector2(w/2,-2));
		wall.setSize(w*10, 2);
	}

	protected void generateBlocs() {
			for(int i=0 ; i<currentMap.getWidth(); ++i ) {
			for(int j=0 ; j<currentMap.getHeight(); ++j ) {
				
				int current = currentMap.get(j, i);
				String neighbors = "";
				Vector2[] v = new Vector2[]{new Vector2(0,1),
											new Vector2(1,0),
											new Vector2(0,-1),
											new Vector2(-1,0)};
				
				for(int k=0 ; k<4; ++k ) {
					
					int n = Block.None.ordinal();
					int line = (int) (j+v[k].y);
					int col = (int) (i+v[k].x);
					
					if(currentMap.isIn(line, col))
						n = currentMap.get(line, col);
					if(n == current)
						neighbors += "1";
					else neighbors += "0";
				}

				Entity e = BlockFactory.createBlock(Block.values()[current], mSimController, i, j, neighbors, environment);
				if(e instanceof Nored)
					noredParts.add((Nored) e);
					
			}
		}
	}

	public void addObstacle(Rectangle r) {
		heatmap.addObstacle(r);
		if(EngineValues.awesomeLight)
			lightmap.addObstacle(r);
	}

	public void addActor(HeatActor entity) {
		heatmap.addActor(entity);
		if(EngineValues.awesomeLight)
			lightmap.addActor(entity);
	}

	public void removeActor(Entity entity) {
		heatmap.removeActor(entity);
		if(EngineValues.awesomeLight)
			lightmap.removeActor(entity);
	}
}
