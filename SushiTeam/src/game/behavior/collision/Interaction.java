package game.behavior.collision;

import com.badlogic.gdx.utils.Array;

import engine.behavior.tools.Collision;
import engine.entity.Entity;
import engine.message.BaseMessage;
import engine.message.DeletedMessage;
import engine.message.InputMessage;
import engine.message.MessageType;
import game.behavior.tags.CollectableTag;
import game.message.InteractionMessage;

public class Interaction extends Collision{

	protected Array<Integer> contacts = new Array<Integer>();

	@Override
	public boolean handleMessage(BaseMessage msg) {
		boolean b =  super.handleMessage(msg);
		if(msg.messageType == MessageType.Input){
			InputMessage m = (InputMessage) msg;
			if(!m.used && m.mAAction && contacts.size > 0){
				m.used = true;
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
			if(e.hasBehaviour(CollectableTag.class))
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
