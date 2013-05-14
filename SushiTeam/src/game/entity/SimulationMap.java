package game.entity;

import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Constants;
import game.behavior.TouchpadGUI;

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
	protected void initActions() throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		int s = 4;
		float w = getSize().x;
		float h = getSize().y;
		getBody().setTransform(new Vector2(w/2,h/2), 0);
		TextureRenderer r = setRenderer(TextureRenderer.class.getName());
		r.setTexture("ground");	
		generateLimits(w, h);
		generateBuildings(s, w, h);
		createBehavior(TouchpadGUI.class.getName());
	}

	protected void generateLimits(float w, float h)
			throws InstantiationException, IllegalAccessException,
			ClassNotFoundException {
		ExtWall wall = mSimController.createEntity(ExtWall.class.getName(), 0, 0);
		wall.getBody().setTransform(new Vector2(w/2,-2),wall.getBody().getAngle());
		wall.setSize(w/2, 2);
		
		wall = mSimController.createEntity(ExtWall.class.getName(), 0, 0);
		wall.setSize(w/2, 2);
		wall.getBody().setTransform(new Vector2(w/2,h+2),wall.getBody().getAngle());

		wall = mSimController.createEntity(ExtWall.class.getName(), 0, 0);
		wall.setSize(2, h/2);
		wall.getBody().setTransform(new Vector2(w+2,h/2),wall.getBody().getAngle());

		wall = mSimController.createEntity(ExtWall.class.getName(), 0, 0);
		wall.setSize(2, h/2);
		wall.getBody().setTransform(new Vector2(-2,h/2),wall.getBody().getAngle());
	}

	protected void generateBuildings(int s, float w, float h)
			throws InstantiationException, IllegalAccessException,
			ClassNotFoundException {
		int nbW = (int) (w/s);
		for(int i = -1 ; i <nbW+1; ++i ){

			Wall wall = mSimController.createEntity(Wall.class.getName(), i, 0);
			wall.getBody().setTransform(new Vector2(s/2f+i*s,s/2),wall.getBody().getAngle());
			
			wall = mSimController.createEntity(Wall.class.getName(), i, 0);
			wall.getBody().setTransform(new Vector2(s/2f+i*s,h-s/2),wall.getBody().getAngle());
		}
	}


}
