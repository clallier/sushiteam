package game.state;

import com.badlogic.gdx.math.Vector2;

import engine.Entity;


public class RandomMotion extends MoveState {
	Vector2 mDirection;
	int mCurrent;
	
	public RandomMotion(Entity e){
		super(e);
		mDirection = new Vector2(-1,0);
		mCurrent = 0;
	}

	@Override
	public void onEnter() {
	}

	@Override
	public void onExit() { //sorte de l'etat => passage dans un autre état
		mDirection = Vector2.Zero;
		sendMessage(Vector2.Zero, false, false);
	}
	@Override
	public void onUpdate(float dTime) {		
		if(mWayPointListener.getDir() != null) {	
			mDirection = mWayPointListener.getDir();
		}
		sendMessage(mDirection, false, false);
		
	}

	@Override
	public MoveState getClone() {
		return new RandomMotion(mEntity);
	}
}
