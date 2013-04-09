package game.entity;

import com.badlogic.gdx.physics.box2d.PolygonShape;

import engine.Entity;
import engine.message.BaseMessage;
import engine.message.CollisionMessage;
import engine.message.MessageType;

public class Beam extends Entity{

	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(super.sendMessage(msg))
			return true;
		if(msg.messageType == MessageType.BeginCollision){
			CollisionMessage c = (CollisionMessage) msg;
			mSimController.removeEntity(c.getOtherEntityId());
			return true;
		}
		return false;
	}
	
	@Override
	protected void initFixture() {
		PolygonShape s = new PolygonShape();
		s.setAsBox(100, 1);
		getBody().createFixture(s,1.0f).setSensor(true);

	}

}
