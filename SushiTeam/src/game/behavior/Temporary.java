package game.behavior;

import engine.behavior.Behavior;

public class Temporary extends Behavior{

	/* Time in millis */
	float timer = 100;
	
	public float getTimer() {
		return timer;
	}
	
	public void setTimer(float timer) {
		this.timer = timer;
	}

	@Override
	public void update(float dTime) {
		timer -= dTime;
		if (timer <= 0)
			mEntity.destroy();
	}
	
}
