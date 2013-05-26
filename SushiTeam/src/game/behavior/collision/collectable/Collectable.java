package game.behavior.collision.collectable;

import engine.Entity;
import engine.message.BaseMessage;
import game.behavior.collision.Collision;
import game.message.InteractionMessage;
import game.message.SushiMessageType;

public abstract class Collectable extends Collision{
	

	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		boolean b =  super.sendMessage(msg);
		if(msg.messageType == SushiMessageType.Interact){
			InteractionMessage i = (InteractionMessage) msg;
			Entity from = mSimController.getEntity(i.from);
			interact(from);
			b = true;
		}
		return b;
	}
	
	public abstract void interact(Entity from);



}
