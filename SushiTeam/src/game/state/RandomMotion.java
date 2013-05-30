package game.state;

import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import game.Constants;


public class RandomMotion extends MoveState {
	Vector2 mDirection;
	float mDelayMax = 400, mDelay = 0;
	
	public RandomMotion(Entity e){
		super(e);
		mDirection = new Vector2();
	}

	@Override
	public void onEnter() {
		Vector2 v = mEntity.getBody().getPosition().cpy();
		Vector2 v2 = v.sub(Constants.worldw/2f,Constants.worldh/2f);
		Vector2 v3 = v2.nor();
		mDirection = v3;
		mDelay = mDelayMax;
		
		//System.out.println("Mob "+ mEntity.getId() + " goto " + mDirection);
	}

	@Override
	public void onExit() {
		//mDirection = Vector2.Zero;
		//sendMessage(Vector2.Zero, false, false);
	}
	@Override
	public void onUpdate(float dTime) {		

		if((mDelay -= dTime) > 0)
			return; 
			
		if(mWaypointListener != null && mWaypointListener.isColliding()) {	
			mDirection = mWaypointListener.getDir();
			mWaypointListener.setColliding(false);
			mDelay = mDelayMax;
		}
		else if(mCollider != null && mCollider.isColliding()){
			mDirection = mCollider.getDir();
			mDelay = mDelayMax;
		}
		else if(mCollider != null && mCollider.isWallColliding()){
			if(mEntity.getBody().getPosition().y > Constants.worldh/2f)
				mDirection.rotate(90f);
			else 
				mDirection.rotate(-90f);
			mDelay = mDelayMax;
		}
			
		sendMessage(mDirection, false, false);
		
	}

	@Override
	public MoveState getClone() {
		return new RandomMotion(mEntity);
	}
}
