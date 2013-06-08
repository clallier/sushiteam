package game.state;

import com.badlogic.gdx.math.Vector2;

import engine.entity.Entity;
import engine.fsm.state.State;
import engine.message.InputMessage;

public abstract class EntityState extends State{
	protected Entity mEntity;

	
	public EntityState(Entity e){
		super();
		this.mEntity = e;
	}
	
	public Entity getEntity() {
		return mEntity;
	}

	public void setEntity(Entity mEntity) {
		this.mEntity = mEntity;
	}

	protected boolean sendMessage(Vector2 velocity,Vector2 dir, boolean AAction, boolean BAction) {
		return mEntity.sendMessage(new InputMessage(mEntity.getId(), velocity,dir, AAction, BAction));
	}
	protected boolean sendMessage(Vector2 velocity, boolean AAction, boolean BAction) {
		return mEntity.sendMessage(new InputMessage(mEntity.getId(), velocity,velocity, AAction, BAction));
	}
	
}
