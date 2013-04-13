package game.state;

import com.badlogic.gdx.math.Vector2;

import engine.message.PositionMessage;


public class Seeking extends EntityState{
	Vector2 direction = new Vector2(0,0);
	private float timeToChange;
	
	@Override
	public void onEnter() {
		// TODO Auto-generated method stub
	}

	@Override
	public void onExit() {
		direction = new Vector2(0,0);
		getSimulation().sendMessage(new PositionMessage(getEntity().getId(),direction));
	}

	@Override
	public void onUpdate(float dTime) {
		if(timeToChange <= 0){
			updateDirection();
			timeToChange = getSimulation().getRNG().nextFloat()*1000;
			getSimulation().sendMessage(new PositionMessage(getEntity().getId(),direction));
		}
		else{
			timeToChange-= dTime;
		}
	}

	private void updateDirection() {
		direction.x = 0;
		direction.y = 0;
		boolean x = getSimulation().getRNG().nextBoolean();
		int dir = getSimulation().getRNG().nextInt(2);
		if(dir == 0)
			dir = -1;
		if(x){
			direction.x = dir;
		}else{
			direction.y = dir;
		}
	}


}
