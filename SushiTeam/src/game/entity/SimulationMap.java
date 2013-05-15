package game.entity;

import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import engine.behavior.TextureRenderer;
import engine.message.InputMessage;
import game.Constants;

public class SimulationMap extends Entity {

	private boolean A;	
	private boolean B;
	private Vector2 dir = new Vector2();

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
		int s = 4;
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

	protected void generateBuildings(int s, float w, float h) {
		int nbW = (int) (w/s);
		for(int i = -1 ; i <nbW+1; ++i ){

			Wall wall = (Wall) mSimController.createEntity(new Wall(), i, 0);
			wall.getBody().setTransform(new Vector2(s/2f+i*s,s/2),wall.getBody().getAngle());

			wall = (Wall) mSimController.createEntity(new Wall(), i, 0);
			wall.getBody().setTransform(new Vector2(s/2f+i*s,h-s/2),wall.getBody().getAngle());
		}
	}

	public void sendMessage(){
		mSimController.sendMessage(new InputMessage(mSimController.getPlayers().get(0).getId(),dir, A, B));

	}

	public void setA(boolean a){
		A = a;
	}

	public void setB(boolean b) {
		B = b;
	}

	public void setDir(Vector2 dir) {
		if(dir.x != this.dir.x || dir.y != this.dir.y){
			this.dir = dir.cpy();
			sendMessage();
		}
	}

	public void setAB(boolean a, boolean b) {
		boolean changed = false;

		if(a != A){
			changed = true;
			if(b != B)
				changed = true;

			setA(a);
			setB(b);

			if(changed)
				sendMessage();
		}
	}
}
