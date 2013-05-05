package game.state;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;


public class RandomMotion extends MoveState{
	Vector2 mDirection;
	private float mTimeBase, mTimeToChange;
	Array<Vector2> mPath;
	int mCurrent;

	public RandomMotion(){
		super();
		mDirection = new Vector2();
		mTimeBase = mTimeToChange = 200;
		mPath = new Array<Vector2>();
		mCurrent = 0;
	}

	public RandomMotion(Entity e){
		super(e);
	}

	@Override
	public void onEnter() {
		// TODO Auto-generated method stub
	}

	@Override
	public void onExit() {
		mDirection = Vector2.Zero;
		sendMessage(Vector2.Zero, false, false);
	}

	@Override
	public void onUpdate(float dTime) {
		if(mTimeToChange <= 0){
			mDirection = generateDirection();
			mTimeToChange = mTimeBase;
			sendMessage(mDirection, false, false);
		}
		else{
			mTimeToChange-= dTime;
		}
	}

	
	protected Vector2 generateDirection() {
			float dX = MathUtils.random(-.5f+mDirX/2f, .5f+mDirX/2f);
			float dY = MathUtils.random(-.5f+mDirY/2f, .5f+mDirY/2f);
			return new Vector2(dX, dY);
	}

	@Override
	public MoveState getClone() {
		return new RandomMotion();
	}
}
