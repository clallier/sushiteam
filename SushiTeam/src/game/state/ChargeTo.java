package game.state;

import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import engine.message.InputMessage;

public class ChargeTo extends EntityState{
	
	public ChargeTo(Entity e) {
		super(e);
	}

	Vector2 pos;

	
	@Override
	public void onEnter() {
		super.onEnter();
	}
	
	@Override
	public void onExit() {
		
	}

	@Override
	public void onUpdate(float dTime) {
		Vector2 p = mEntity.getBody().getPosition();
		getSimulation().sendMessage(new InputMessage(mEntity.getId(),new Vector2(pos.x-p.x,pos.y-p.y),false,false));
	}

	public Vector2 getPos() {
		return pos;
	}

	public void setPos(Vector2 pos) {
		this.pos = pos;
	}
}
