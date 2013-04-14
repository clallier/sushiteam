package game.state;

import engine.Entity;
import engine.fsm.State;

public abstract class EntityState extends State{
	protected Entity mEntity;

	public EntityState(){
		super();
	}
	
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
	
	
}
