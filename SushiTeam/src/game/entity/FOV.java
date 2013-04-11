package game.entity;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationController;
import engine.message.BaseMessage;
import engine.message.CollisionMessage;
import engine.message.MessageType;

public class FOV extends Entity{

	private Array<Integer> contacts;
	private Entity subject;
	
	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
		contacts = new Array<Integer>();
	}
	
	@Override
	protected void initFixture() {
		
	}

	@Override
	public boolean sendMessage(BaseMessage msg) {
		super.sendMessage(msg);
		
		if(msg.messageType == MessageType.BeginCollision){
			CollisionMessage c = (CollisionMessage) msg;
			if(c.getOtherEntityId() != subject.getId())
				contacts.add(c.getOtherEntityId());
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

	@Override
	public void update(float dTime) {
		super.update(dTime);
		getBody().setTransform(subject.getBody().getPosition(), subject.getBody().getAngle());
	}
	
	public boolean hasTarget() {
		return contacts.size > 0;
	}
	
}
