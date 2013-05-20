package game.state;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import game.Constants;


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

	}

	public void setOrientation(float dX, float dY) {
		super.setOrientation(dX, dY);
		generatePath();
	}

	private void generatePath() {

		mPath.clear();
		Vector2 pos = mEntity.getBody().getPosition().cpy();
		Vector2 tar = null;
		if(Math.abs(mDirX) >= 0){
			float x = (1+mDirX*MathUtils.random())*Constants.worldw/2;
			tar = new Vector2(x,pos.y);
			float d = tar.x - pos.x;
			while(Math.abs(d) > 5){
				float dx = MathUtils.random(d);
				d-= dx;
				float dy = (1+(MathUtils.random()-0.5f)*0.8f)*Constants.worldh/2;
				pos.x += dx;
				pos.y = dy;
				mPath.add(new Vector2(pos.x,pos.y));
			}
		}else{
			float y = (1+mDirY*MathUtils.random())*Constants.worldh/2;
			tar = new Vector2(pos.x,y);
			float d = tar.y - pos.y;
			while(Math.abs(d) > 5){
				float dy = MathUtils.random(d);
				d-= dy;
				float dx = (1+(MathUtils.random()-0.5f)*0.8f)*Constants.worldw/2;
				pos.x = dx;
				pos.y += dy;
				mPath.add(new Vector2(pos.x,pos.y));
			}
		}
		System.out.println("new tar " + tar);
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
		while(mPath.size == 0){
			setOrientation(MathUtils.random(2)-1, MathUtils.random(2)-1);
		}
		Vector2 point = getCurrentPoint();
		Vector2 p = mEntity.getBody().getPosition();
		float dX = MathUtils.random()*(point.x-p.x);
		float dY = MathUtils.random()*(point.y-p.y);
		if(Math.abs(dX) > Math.abs(dY)){
			dY = 0;
			dX = Math.signum(dX)/2;
		}else{
			dY =Math.signum(dY)/2;
			dX = 0;
		}
		return new Vector2(dX, dY);
	}

	private Vector2 getCurrentPoint() {
		Vector2 pos = mEntity.getBody().getPosition();
		Vector2 point = mPath.get(0);
		if(Math.abs(mDirX) >= 0){
			if(Math.signum(point.x-pos.x) != Math.signum(mDirX)){
				mPath.removeIndex(0);
			}
		}else{
			if(Math.signum(point.y-pos.y) != Math.signum(mDirY)){
				mPath.removeIndex(0);
			}
		}
		return point;
	}

	@Override
	public MoveState getClone() {
		return new RandomMotion();
	}
}
