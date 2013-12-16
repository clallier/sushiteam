package game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.ContactListenerImpl;
import engine.ILeaderboard;
import engine.SimulationController;
import engine.ad.IActivityRequestHandler;
import engine.defines.EngineValues;
import engine.entity.Entity;
import game.behavior.HeatActor;
import game.constants.Anims;
import game.constants.Constants;
import game.constants.Models;
import game.entity.SushiHero;
import game.scene.GameScene;
import game.scene.Options;
import game.scene.Score;
import game.scene.Splash;


public class SushiController extends SimulationController {
	public static final float TILE_SIZE = 1.6f;
	public boolean p = false;

	public SushiController(ILeaderboard l, IActivityRequestHandler requestHandler){
		super(requestHandler);
		this.board = l;
	}

	@Override
	public void init(String file) {
		PolygonShape s = new PolygonShape();
		s.setAsBox(0.1f, 0.1f); 
		long seed = s.toString().hashCode(); //seed is the address of the shape :D
		MathUtils.random.setSeed(seed);

		Constants.load();
		Anims.load(mSimulationRenderer.mAssets);
		Models.load(mSimulationRenderer.mAssets);
		
		board.init(this);
		
		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		
		addScene("Splash", new Splash(this));
		addScene("Config", new Options(this));
		addScene("Scenario", new GameScene(this));
		addScene("Score", new Score(this));

		if(Constants.ScoreDebug){
			switchScene("Score", true);
		}else{
			if(Constants.showGUIScreen){
				switchScene("Splash", true);
			}else{
				switchScene("Scenario", true,new Vector2(3,5));//TEST OFFSET
			}
		}
		getSimulationRenderer().setCamPos(WORLD_W * 10/2,
										  WORLD_H * 10/2);
	}

	@Override
	public void update(float dTime) {
		super.update(dTime);

		if(Gdx.input.isKeyPressed(Keys.TAB) && Constants.cheatEnabled ){
			if(!p){
				p = true;
				EngineValues.box2DDebug = !EngineValues.box2DDebug;
			}
		}else
			p = false;
			}

	public void addObstacle(Entity e){
		Rectangle r = new Rectangle();
		r.x = e.getRelativePosition().x-e.getSize().x;
		r.y = e.getRelativePosition().y-e.getSize().y;
		r.width = 2*e.getSize().x;
		r.height = 2*e.getSize().y;
		for (Entity p : getPlayers()) {
			SushiHero h = (SushiHero) p;
			h.getHeatMap().addObstacle(r);
		}
	}

	@Override
	public void resize(int width, int height) {
		super.resize(width, height);
	}

	@Override
	public void dispose() {
		super.dispose();
	}

	@Override
	public void removeEntity(int id) {
		super.removeEntity(id);
		Entity e = getEntity(id);
		if(e instanceof HeatActor){
			for (Entity p : getPlayers()) {
				SushiHero h = (SushiHero) p;
				h.getHeatMap().removeActor(e);
			}
		}
	}

	@Override
	public Entity registerEntity(Entity entity, float i, float j) {
		entity = super.registerEntity(entity, i, j);
		if(entity instanceof HeatActor){
			for (Entity p : getPlayers()) {
				SushiHero h = (SushiHero) p;
				h.getHeatMap().addActor((HeatActor) entity);
			}
		}
		return entity;
	}
	
	public static Vector2 snapToGrid(Vector2 pos) {
		pos.x = (float) Math.floor(pos.x/TILE_SIZE)*TILE_SIZE;
		pos.y = (float) Math.floor(pos.y/TILE_SIZE)*TILE_SIZE;
		return pos;
	}
	
	@Override
	public void setWorldSize(int w, int h) {
		this.TILE_W = w;
		this.TILE_H = h;
		this.WORLD_W = TILE_W * TILE_SIZE;
		this.WORLD_H = TILE_H * TILE_SIZE;
	}
}
