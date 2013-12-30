package game.entity;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.SimulationRenderer.Layer;
import engine.behavior.TextureRenderer;
import engine.defines.EngineValues;
import engine.entity.Entity;
import engine.tileMap.ArrayGrid;
import game.SushiController;
import game.behavior.HeatActor;
import game.behavior.Heatmap;
import game.behavior.LightMap;
import game.constants.Constants.Block;
import game.constants.Textures;
import game.factory.BlockFactory;

public class SimulationMap extends Entity {

	ArrayGrid<Integer> currentMap;
	public int w ;
	public int h;
	private Heatmap heatmap;
	private LightMap lightmap;

	public Heatmap getHeatMap() {
		return heatmap;
	}

	public LightMap getLightmap() {
		return lightmap;
	}

	public SimulationMap(ArrayGrid<Integer> map) {
		this.currentMap = map;
		this.w = map.getWidth();
		this.h = map.getHeight();

	}

	@Override
	protected void initFixture() {
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(mSimController.WORLD_W, mSimController.WORLD_H); //in pix
	}


	public void addTarget(HeatActor a){
		heatmap.setTarget(a);
	}
	
	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		// TODO Auto-generated method stub
		super.init(id, simController, pos);

	}

	@Override
	protected void initActions() {
		int lightScale = 16;
		heatmap = (Heatmap) createBehavior(new Heatmap(null, w, h, SushiController.TILE_SIZE));
		mSimController.setWorld(this);
		if(EngineValues.awesomeLight)
			lightmap = (LightMap) createBehavior(new LightMap(null, mSimController.TILE_W*lightScale, mSimController.TILE_H*lightScale, SushiController.TILE_SIZE/lightScale));
		setSize(w*SushiController.TILE_SIZE, h*SushiController.TILE_SIZE);
		float w = getSize().x;
		float h = getSize().y;
		setPosition(new Vector2(w/2,h/2));
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		//hr.setTexture(Textures.ground);
		r.setLayer(Layer.Background);
		generateBlocs();
		generateLimits(w, h);
	}

	protected void generateLimits(float w, float h) {

		ExtWall wall = (ExtWall) mSimController.registerEntity(new ExtWall(), 0, 0);
		wall.setSize(w*10, 2);
		wall.setPosition(new Vector2(w/2,h+2));

		wall = (ExtWall) mSimController.registerEntity(new ExtWall(), 0, 0);
		wall.setPosition(new Vector2(w/2,-2));
		wall.setSize(w*10, 2);
//
//		wall = (ExtWall) mSimController.registerEntity(new ExtWall(), 0, 0);
//		wall.setSize(2, h*10);
//		wall.setPosition(new Vector2(-2,h/2));
//
//		wall = (ExtWall) mSimController.registerEntity(new ExtWall(), 0, 0);
//		wall.setSize(2, h*10);
//		wall.setPosition(new Vector2(w+2,h/2));

		/*
		float bh = 3.6f;
		int n = (int) ((h-2*4)/bh);
		for(int i = 0;i < n;i++){
			BarricadeWall b = (BarricadeWall) mSimController.createEntity(new BarricadeWall(), 0,0);
			b.removeBehavior(AllyTag.class);
			b.removeBehavior(EnnemyTAG.class);
			b.dammage.setValues(1000000, 1000);
			b.getBody().setTransform(new Vector2(-1.1f,(i)*2*bh+2.1f),MathUtils.PI/2);
			b.setSize(2.6f, 1);

			Entity e = mSimController.createEntity(new Mine(this),-3,(i)*2*bh+0.5f+6);
			e.getBody().setActive(false);
			e = mSimController.createEntity(new Mine(this),-3,(i)*2*bh-0.5f+5);
			e.getBody().setActive(false);
			e = mSimController.createEntity(new Turret(),-5.5f,(i)*2*bh-0.5f+6);
			e.getBody().setActive(false);
		}
		 */
	}

	protected void generateBlocs() {

		for(int i=0 ; i<currentMap.getWidth(); ++i ){
			for(int j=0 ; j<currentMap.getHeight(); ++j ){
				BlockFactory.createBlock(Block.values()[currentMap.get(j, i)], mSimController, i, j);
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

	@Override
	public void update(float dTime) {
		super.update(dTime);
	}

}
