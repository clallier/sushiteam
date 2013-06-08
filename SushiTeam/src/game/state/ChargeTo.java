package game.state;

import com.badlogic.gdx.math.Vector2;

import engine.entity.Entity;
import engine.message.InputMessage;

public class ChargeTo extends EntityState{
	
	public ChargeTo(Entity e) {
		super(e);
	}

	protected Vector2 pos;

	
	@Override
	public void onEnter() {
		super.onEnter();
	}
	
	@Override
	public void onExit() {
		getSimulation().sendMessage(new InputMessage(mEntity.getId(),new Vector2(0,0),new Vector2(0,0),false,false));
	}

	@Override
	public void onUpdate(float dTime) {
		Vector2 p = mEntity.getBody().getPosition();
		getSimulation().sendMessage(new InputMessage(mEntity.getId(),new Vector2(pos.x-p.x,pos.y-p.y),new Vector2(pos.x-p.x,pos.y-p.y),false,false));
	}

	public Vector2 getPos() {
		return pos;
	}

	public void setPos(Vector2 pos) {
		this.pos = pos;
	}
}
