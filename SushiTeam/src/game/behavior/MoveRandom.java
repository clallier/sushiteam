package game.behavior;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.MessageType;
import engine.message.InputMessage;

public class MoveRandom extends Behavior {

	private Vector2 mDirection = new Vector2(0,0);
	private float mSpeed = 10;
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == MessageType.Input && msg.destEntityID == mEntity.getId()){
			InputMessage m = (InputMessage) msg;
			mDirection.x = m.mXY.x;
			mDirection.y = m.mXY.y;
			return true;
		}
		return false;
	}
	
	@Override
	public void update(float dTime) {
		Vector2 vel = new Vector2(0,mDirection.y*mSpeed );
		if(Math.abs(mDirection.x) >= Math.abs(mDirection.y)){
			vel = new Vector2(mDirection.x*mSpeed,0);
		}
		mEntity.getBody().setLinearVelocity(vel);
		if(mDirection.y != 0 ){
			mEntity.getBody().setTransform(mEntity.getBody().getPosition(),(float) (mDirection.y*Math.PI/2));
		}
		if(mDirection.x != 0 ){
			mEntity.getBody().setTransform(mEntity.getBody().getPosition(),(MathUtils.PI/2 + mDirection.x*MathUtils.PI/2));
		}
	}

	public void setSpeed(float speed) {
		mSpeed = speed;
	}

}
