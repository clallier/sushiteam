package game.entity;

import com.badlogic.gdx.physics.box2d.CircleShape;

import engine.Entity;
import engine.message.BaseMessage;
import engine.message.CollisionMessage;
import engine.message.MessageType;


public class Bullet extends Entity{

	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(super.sendMessage(msg))
			return true;
		if(msg.messageType == MessageType.BeginCollision){
			CollisionMessage c = (CollisionMessage) msg;
			mSimController.removeEntity(c.getOtherEntityId());
			mSimController.removeEntity(getId());
			return true;
		}
		return false;
	}
	
	@Override
	protected void initFixture() {
		CircleShape c = new CircleShape();
		c.setRadius(1);
		getBody().createFixture(c,1f).setSensor(true);
	}

}
