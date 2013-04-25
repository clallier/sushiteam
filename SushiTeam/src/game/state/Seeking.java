package game.state;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.Entity;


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
		direction = Vector2.Zero;
		sendMessage(Vector2.Zero, false, false);
	}

	@Override
	public void onUpdate(float dTime) {

		if(timeToChange <= 0){
			updateDirection();
			timeToChange = MathUtils.random(1000);
			System.out.println(direction);
			sendMessage(direction, false, false);
		}
		else{
			timeToChange-= dTime;
		}
	}

	private void updateDirection() {
		direction = new Vector2(0,0);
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
