package game.behavior.collision;

import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.message.BaseMessage;
import engine.message.DeletedMessage;
import engine.message.MessageType;
import game.behavior.collision.collectable.Collectable;
import game.message.InteractionMessage;
import game.message.SushiMessageType;

public class Interaction extends Collision{

	protected Array<Integer> contacts = new Array<Integer>();

	@Override
	public boolean sendMessage(BaseMessage msg) {
		boolean b =  super.sendMessage(msg);
		if(msg.messageType == SushiMessageType.Interact){
			if(contacts.size > 0){
				System.out.println("interact with " + mEntity.getId());
				mSimController.sendMessage(new InteractionMessage(mEntity.getId(),contacts.get(0)));
				b = true;
			}
		}
		if(msg.messageType == MessageType.Delete){
			DeletedMessage d = (DeletedMessage) msg;
			int id = d.getId();
			while(contacts.contains(d.getId(), false)){
				contacts.removeValue(id, false);
			}
		}
		return b;
	}
	
	@Override
	protected void onCollisionBegin(int otherId) {
		if(otherId != mEntity.getId())
		{
			Entity e = mSimController.getEntity(otherId);
			if(e.hasBehavior(Collectable.class))
				contacts.add(otherId);
		}	
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		contacts.removeValue(otherId, false);
	}

	@Override
	public void update(float dTime) {
	}

}
