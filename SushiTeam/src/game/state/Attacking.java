package game.state;

import com.badlogic.gdx.math.Vector2;

import engine.message.PositionMessage;


public class Attacking extends EntityState{

	@Override
	public void onEnter() {
		getSimulation().sendMessage(new PositionMessage(getEntity().getId(),new Vector2(0,0)));
	}

	@Override
	public void onExit() {
		// TODO Auto-generated method stub
	}

	@Override
	public void onUpdate(float dTime) {
		
	}


}
