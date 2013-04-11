package game.behavior.collision;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.CollisionMessage;
import engine.message.MessageType;

public abstract class Collision extends Behavior{

	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == MessageType.BeginCollision){
			CollisionMessage c = (CollisionMessage) msg;
			onCollision(c.getOtherEntityId());
			return true;
		}
		return false;
	}

	protected abstract void onCollision(int otherId);

	
}
