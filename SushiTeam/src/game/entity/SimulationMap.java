package game.entity;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import engine.SimulationRenderer.Layer;
import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import engine.tileMap.ArrayGrid;
import game.SushiController;
import game.behavior.HeatActor;
import game.behavior.Heatmap;
import game.behavior.LightMap;
import game.constants.Constants.Block;
import game.constants.Textures;

public class SimulationMap extends Entity {

	ArrayGrid<Integer> currentMap;
	int w, h ;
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
		mSimController.setWorldSize(this,w, h);
		return new Vector2(mSimController.WORLD_W, mSimController.WORLD_H); //in pix
	}


	public void addTarget(HeatActor a){
		heatmap.setTarget(a);
	}

	@Override
	protected void initActions() {
		int lightScale = 8;

		heatmap = (Heatmap) createBehavior(new Heatmap(null, mSimController.TILE_W, mSimController.TILE_H, SushiController.TILE_SIZE));
		lightmap = (LightMap) createBehavior(new LightMap(null, mSimController.TILE_W*lightScale, mSimController.TILE_H*lightScale, SushiController.TILE_SIZE/lightScale));


		float w = getSize().x;
		float h = getSize().y;
		setPosition(new Vector2(w/2,h/2));
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.ground);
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

		wall = (ExtWall) mSimController.registerEntity(new ExtWall(), 0, 0);
		wall.setSize(2, h*10);
		wall.setPosition(new Vector2(-2,h/2));

		wall = (ExtWall) mSimController.registerEntity(new ExtWall(), 0, 0);
		wall.setSize(2, h*10);
		wall.setPosition(new Vector2(w+2,h/2));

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

				// indestructible walls
				if(currentMap.get(j, i) == Block.Wall.ordinal()) {
					Wall wall = (Wall) mSimController.registerEntity(new Wall(), 
							i*SushiController.TILE_SIZE*1+SushiController.TILE_SIZE/2, 
							j*SushiController.TILE_SIZE*1+SushiController.TILE_SIZE/2);
					//mSimController.addObstacle(wall);
				}

				// barricades
				else if (currentMap.get(j, i) == Block.Barricade.ordinal()) {
					BarricadeWall barricade = (BarricadeWall) mSimController.registerEntity(new BarricadeWall(), 
							i*SushiController.TILE_SIZE*1+SushiController.TILE_SIZE/2, 
							j*SushiController.TILE_SIZE*1+SushiController.TILE_SIZE/2);
					mSimController.addObstacle(barricade); //TODO 
				}
			}
		}
	}

	public void addObstacle(Rectangle r) {
		heatmap.addObstacle(r);
		lightmap.addObstacle(r);
	}

	public void addActor(HeatActor entity) {
		heatmap.addActor(entity);
		lightmap.addActor(entity);
	}

	public void removeActor(Entity entity) {
		heatmap.removeActor(entity);
		lightmap.removeActor(entity);
	}


}
