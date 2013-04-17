package game.behavior;

import engine.behavior.Behavior;
import game.message.PheromoneMessage;

public class PheromonBeacon extends Behavior{

	float time = 0;
	@Override
	public void update(float dTime) {
		if(time < 200)
			time+=dTime;
		else{
			mSimController.sendMessage(new PheromoneMessage(mEntity.getId()));
			time = 0;
		}
	}

}
