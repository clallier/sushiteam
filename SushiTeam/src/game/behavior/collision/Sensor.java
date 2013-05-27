package game.behavior.collision;

import engine.Entity;
import engine.message.CollisionMessage;
import engine.message.MessageType;
import game.behavior.Dammageable;

public class Sensor extends Collision{
	int id = -1;
	Entity src;
	public Sensor(Entity src) {
		this.src = src;
	}

	@Override
	protected void onCollisionBegin(int otherId) {
		id = otherId;
		if(id >= 0){
			Entity tar = mSimController.getEntity(id);
			if(tar != null && tar.hasBehaviour(Dammageable.class)){
				System.out.println("sensor collide with " + id);
				mSimController.sendMessage(new CollisionMessage(src.getId(),MessageType.BeginCollision, id, true));//collision by proxy or new msg?
				id=-1;	
			}
		}
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		
	}

	@Override
	public void update(float dTime) {

	}

}
