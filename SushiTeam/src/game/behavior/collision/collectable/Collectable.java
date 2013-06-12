package game.behavior.collision.collectable;

import engine.Entity;
import engine.message.BaseMessage;
import game.behavior.collision.Collision;
import game.message.InteractionMessage;
import game.message.SushiMessageType;

public abstract class Collectable extends Collision{
	

	
	@Override
	public boolean handleMessage(BaseMessage msg) {
		boolean b =  super.handleMessage(msg);
		if(msg.messageType == SushiMessageType.Interact){
			InteractionMessage i = (InteractionMessage) msg;
			Entity from = mSimController.getEntity(i.from);
			b = interact(from);
		}
		return b;
	}
	
	public abstract boolean interact(Entity from);



}
