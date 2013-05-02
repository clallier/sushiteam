package game.state;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;


public class Charge extends MoveState{
	Vector2 mDirection;
	Vector2 lastPosition = null;
	Array<Vector2> mPath;
	float chargeSpeed = 0.3f;
	int mCurrent;

	public Charge(){
		super();
		mDirection = new Vector2();
		mPath = new Array<Vector2>();
		mCurrent = 0;
	}
	
	public Charge(Entity e){
		super(e);
	}
	
	@Override
	public void onEnter() {
		lastPosition = new Vector2(mEntity.getBody().getPosition());
	}

	@Override
	public void onExit() {
		mDirection = Vector2.Zero;
		sendMessage(Vector2.Zero, false, false);
	}

	@Override
	public void onUpdate(float dTime) {
		if(lastPosition.epsilonEquals(mEntity.getBody().getPosition(),0f)){
			mDirection = generateDirection();
			sendMessage(mDirection, false, false);
		}
		lastPosition.x = mEntity.getBody().getPosition().x;
		lastPosition.y = mEntity.getBody().getPosition().y;
	}
	protected Vector2 generateDirection() {
		float dX = 0; float dY = 0;
		boolean neg = MathUtils.randomBoolean();
		if(Math.abs(mDirX) >= Math.abs(mDirY)){
			if(neg)
				dX = -chargeSpeed;
			else
				dX = chargeSpeed;
		}else{
			if(neg)
				dY = -chargeSpeed;
			else
				dY = chargeSpeed;
		}
		return new Vector2(dX, dY);
	}

	public void setOrientation(float dX, float dY) {
		mDirX = dX;
		mDirY = dY;
	}

	@Override
	public MoveState getClone() {
		return new Charge();
	}
}
