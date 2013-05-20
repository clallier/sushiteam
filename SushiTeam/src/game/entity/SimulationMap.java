package game.entity;

import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import engine.SimulationRenderer.Layer;
import engine.behavior.TextureRenderer;
import game.Constants;

public class SimulationMap extends Entity {


	@Override
	protected void initFixture() {
	}

	@Override
	protected void initBody(Vector2 pos) {
		super.initBody(pos);
		setmScale(Constants.baseScale);
	}

	@Override
	protected Vector2 initSize() {
		return new Vector2(Constants.worldw,Constants.worldh);
	}

	@Override
	protected void initActions() {
		float s = Constants.buildinSize.x*2-1;
		float w = getSize().x;
		float h = getSize().y;
		getBody().setTransform(new Vector2(w/2,h/2), 0);
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture("ground");	
		generateLimits(w, h);
		generateBuildings(s, w, h);
	}

	protected void generateLimits(float w, float h) {
		ExtWall wall = (ExtWall) mSimController.createEntity(new ExtWall(), 0, 0);
		wall.getBody().setTransform(new Vector2(w/2,-2),wall.getBody().getAngle());
		wall.setSize(w/2, 2);

		wall = (ExtWall) mSimController.createEntity(new ExtWall(), 0, 0);
		wall.setSize(w/2, 2);
		wall.getBody().setTransform(new Vector2(w/2,h+2),wall.getBody().getAngle());

		wall = (ExtWall) mSimController.createEntity(new ExtWall(), 0, 0);
		wall.setSize(2, h/2);
		wall.getBody().setTransform(new Vector2(w+2,h/2),wall.getBody().getAngle());

		wall = (ExtWall) mSimController.createEntity(new ExtWall(), 0, 0);
		wall.setSize(2, h/2);
		wall.getBody().setTransform(new Vector2(-2,h/2),wall.getBody().getAngle());
	}

	protected void generateBuildings(float s, float w, float h) {
		int nbW = (int) (w/s);
		for(int i = 0 ; i <nbW+1; ++i ){

			Wall wall = (Wall) mSimController.createEntity(new Wall(), i, 0);
			wall.getBody().setTransform(new Vector2(s/2f+i*s,s/2),wall.getBody().getAngle());
			wall.getR().setLayer(Layer.Actors2);
			
			wall = (Wall) mSimController.createEntity(new Wall(), i, 0);
			wall.getBody().setTransform(new Vector2(s/2f+i*s,h-s/2),wall.getBody().getAngle());
			wall.getR().setLayer(Layer.Actors0);
		}
	}





}
