package game.behavior;

import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationController;
import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.CollisionMessage;
import engine.message.MessageType;
import game.entity.Hero;

public class FOV extends Behavior{

	private Array<Integer> contacts;
	private Entity subject;
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		contacts = new Array<Integer>();
	};
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		super.sendMessage(msg);
		
		if(msg.messageType == MessageType.BeginCollision){
			CollisionMessage c = (CollisionMessage) msg;
			if(c.getOtherEntityId() != subject.getId())
			{
				Entity e = mSimController.getEntity(c.getOtherEntityId());
				if(e instanceof Hero){
					contacts.add(c.getOtherEntityId());
				}
			}
		}
		
		if(msg.messageType == MessageType.EndCollision){
			CollisionMessage c = (CollisionMessage) msg;
			if(c.getOtherEntityId() != subject.getId())
				contacts.removeValue(c.getOtherEntityId(), false);
		}
		return false;
	}
	
	public void setSubject(Entity subject) {
		this.subject = subject;
	}

	public int getFirstTarget(){
		return contacts.get(0);
	}
	
	public boolean hasTarget() {
		return contacts.size > 0;
	}

	@Override
	public void update(float dTime) {
		
	}
	
}
