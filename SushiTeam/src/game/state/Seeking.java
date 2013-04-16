package game.state;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import engine.message.PositionMessage;


public class Seeking extends EntityState{
	Vector2 direction = new Vector2();
	private float timeToChange = 0;

	public Seeking(){
		super();
	}
	
	public Seeking(Entity e){
		super(e);
	}
	
	@Override
	public void onEnter() {
		// TODO Auto-generated method stub
	}

	@Override
	public void onExit() {
		direction.x = 0;
		direction.y = 0;
		getSimulation().sendMessage(new PositionMessage(getEntity().getId(),direction));
	}

	@Override
	public void onUpdate(float dTime) {

		if(timeToChange <= 0){
			updateDirection();
			timeToChange = MathUtils.random(500);
			getSimulation().sendMessage(new PositionMessage(getEntity().getId(),direction));
		}
		else{
			timeToChange-= dTime;
		}
	}

	private void updateDirection() {
		direction.x = 0;
		direction.y = 0;
		boolean x = MathUtils.randomBoolean();
		int dir = MathUtils.random(1);
		if(dir == 0)
			dir = -1;
		if(x){
			direction.x = dir;
		}else{
			direction.y = dir;
		}
	}


}
