package game.state;

import engine.entity.Entity;
import game.behavior.collision.WaypointListener;

import com.badlogic.gdx.math.Vector2;

public class RandomMotion extends MoveState {
	Vector2 mDirection;
	float mDelayMax = 400, mDelay = 0;
	WaypointListener mWaypointListener = null;
	
	public RandomMotion(Entity e){
		super(e);
		mDirection = new Vector2();
	}

	@Override
	public void onEnter() {
		Vector2 v = new Vector2(getSimulation().WORLD_W/2f,getSimulation().WORLD_H/2f);
		Vector2 v2 = v.sub(mEntity.getRelativePosition());  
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

		if((mDelay -= dTime) <= 0) {
			if(mWaypointListener != null && mWaypointListener.isColliding()) {	
				mDirection = mWaypointListener.getDir();
				mWaypointListener.setColliding(false);
				mDelay = mDelayMax;
			}
			else if(mCollider != null && mCollider.isColliding()){
				//System.out.println("Mob "+ mEntity.getId() + " collide a friend");
				mDirection = mCollider.getDir();
				//changeDirection();
				mDelay = mDelayMax;
			}
			else if(mCollider != null && mCollider.isWallColliding()){
				//System.out.println("Mob "+ mEntity.getId() + " bouncing on wall");
				changeDirection();
				mDelay = mDelayMax;
			}
		}
		
		//System.out.println("Mob "+ mEntity.getId() + " goto " + mDirection);
		sendMessage(mDirection, false, false);
		
	}

	protected void changeDirection() {
		if(mEntity.getRelativePosition().y > getSimulation().WORLD_H/2f) //NOT GOOD
			mDirection.rotate(90f);
		else 
			mDirection.rotate(-90f);
	}

	@Override
	public MoveState getClone() {
		return new RandomMotion(mEntity);
	}
}
