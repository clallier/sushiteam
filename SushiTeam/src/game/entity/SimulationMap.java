package game.entity;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.SimulationRenderer.Layer;
import engine.behavior.TextureRenderer;
import engine.entity.Entity;
import game.behavior.collision.EnnemyTAG;
import game.behavior.tags.AllyTag;
import game.constants.Constants;
import game.constants.Textures;

public class SimulationMap extends Entity {


	@Override
	protected void initFixture() {
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(Constants.worldw,Constants.worldh);
	}

	@Override
	protected void initActions() {
		float s = Constants.buildinSize.x*2;
		float w = getSize().x;
		float h = getSize().y;
		getBody().setTransform(new Vector2(w/2,h/2), 0);
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.ground);
		r.setmScale(new Vector2((Constants.worldw)/30f,(Constants.worldh+1)/35f));
		generateBuildings(s, w, h);
		generateLimits(w, h);
		generateWaypoints();
	}

	private void generateWaypoints() {
		float w = Constants.worldw, h = Constants.worldh;
		Waypoint wp;
		/*
		// center right 
		Waypoint wp = (Waypoint) mSimController.createEntity(new Waypoint(), w-(w/3f), h/2f);
		wp.setValues(new Vector2(-1, 0));
		// center left
		wp = (Waypoint) mSimController.createEntity(new Waypoint(), w/3f, h/2f);
		wp.setValues(new Vector2(1, 0));
		*/
		//*
		// SW
		wp = (Waypoint) mSimController.createEntity(new Waypoint(), 3, 5);
		wp.setValues(new Vector2(0, 1));
		
		// Center W
		wp = (Waypoint) mSimController.createEntity(new Waypoint(), 3, h/2f);
		wp.setValues(new Vector2(1, 0));
		
		// NW
		wp = (Waypoint) mSimController.createEntity(new Waypoint(), 3, h-5);
		wp.setValues(new Vector2(0, -1));

		// SE
		wp = (Waypoint) mSimController.createEntity(new Waypoint(), w-3, 5);
		wp.setValues(new Vector2(-1, 0));
		
		// NE
		wp = (Waypoint) mSimController.createEntity(new Waypoint(), w-3, h-5);
		wp.setValues(new Vector2(-1, 0));
		//*/
	}

	protected void generateLimits(float w, float h) {
		
		ExtWall wall = (ExtWall) mSimController.createEntity(new ExtWall(), 0, 0);
		wall.setSize(w*10, 2);
		wall.getBody().setTransform(new Vector2(w/2,h+2),wall.getBody().getAngle());

		wall = (ExtWall) mSimController.createEntity(new ExtWall(), 0, 0);
		wall.getBody().setTransform(new Vector2(w/2,-2),wall.getBody().getAngle());
		wall.setSize(w*10, 2);

		wall = (ExtWall) mSimController.createEntity(new ExtWall(), 0, 0);
		wall.setSize(2, h*10);
		wall.getBody().setTransform(new Vector2(-2,h/2),wall.getBody().getAngle());
		
		wall = (ExtWall) mSimController.createEntity(new ExtWall(), 0, 0);
		wall.setSize(2, h*10);
		wall.getBody().setTransform(new Vector2(w+2,h/2),wall.getBody().getAngle());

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
	}

	protected void generateBuildings(float s, float w, float h) {
		int nbW = (int) (w/s);
		for(int i = 0 ; i <nbW+1; ++i ){

			Wall wall = (Wall) mSimController.createEntity(new Wall(), i, 0);
			wall.getBody().setTransform(new Vector2(s/2+i*s,s/2),0);
			wall.getR().setLayer(Layer.ActorFG);
			mSimController.addObstacle(wall);
			
			wall = (Wall) mSimController.createEntity(new Wall(), i, 0);
			wall.getBody().setTransform(new Vector2(s/2+i*s,h-s/2),0);
			wall.getR().setLayer(Layer.ActorBG);
			mSimController.addObstacle(wall);
		}
	}





}
