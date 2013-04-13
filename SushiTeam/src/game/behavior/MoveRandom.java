package game.behavior;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.MessageType;
import engine.message.PositionMessage;

public class MoveRandom extends Behavior {

	private Vector2 direction = new Vector2(0,0);
	private float speed = 10;
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == MessageType.SetPosition && msg.destEntityID == mEntity.getId()){
			PositionMessage m = (PositionMessage) msg;
			direction.x = m.delta.x;
			direction.y = m.delta.y;
			return true;
		}
		return false;
	}
	
	@Override
	public void update(float dTime) {
		Vector2 vel = new Vector2(0,direction.y*speed );
		if(direction.x != 0){
			vel = new Vector2(direction.x*speed,0);
		}
		mEntity.getBody().setLinearVelocity(vel);
		if(direction.y != 0 ){
			mEntity.getBody().setTransform(mEntity.getBody().getPosition(),(float) (direction.y*Math.PI/2));
		}
		if(direction.x != 0 ){
			mEntity.getBody().setTransform(mEntity.getBody().getPosition(),(float) (Math.PI/2 + direction.x*Math.PI/2));
		}
	}

}
