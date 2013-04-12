package game.behavior;
import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.MessageType;
import engine.message.PositionMessage;

public class Move extends Behavior {

	private Vector2 direction = new Vector2(0,0);
	private float speed = 1000;
	int i = 0;
	
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == MessageType.SetPosition && msg.destEntityID == mEntity.getId()){
			i = mSimController.getRNG().nextInt();
			PositionMessage m = (PositionMessage) msg;
			direction.x = m.delta.x;
			direction.y = m.delta.y;
			return true;
		}
		return false;
	}
	
	@Override
	public void update(float dTime) {
		mEntity.getBody().setLinearVelocity(new Vector2(0,0));

		Vector2 vel = new Vector2(0,direction.y*speed*mEntity.getBody().getMass() );
		if(direction.x != 0){
			vel = new Vector2(direction.x*speed*mEntity.getBody().getMass(),0);
		}
		mEntity.getBody().applyForceToCenter(vel, true);
		if(direction.y != 0 ){
			mEntity.getBody().setTransform(mEntity.getBody().getPosition(),(float) (direction.y*Math.PI/2));
		}
		if(direction.x != 0 ){
			mEntity.getBody().setTransform(mEntity.getBody().getPosition(),(float) (Math.PI/2 + direction.x*Math.PI/2));
		}
	}

}
