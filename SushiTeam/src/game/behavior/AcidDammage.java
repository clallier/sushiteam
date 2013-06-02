package game.behavior;

import engine.behavior.Behavior;
import game.Constants;
import game.behavior.collision.FOV;
import game.message.DammageMessage;

public class AcidDammage extends Behavior{
	FOV fov;
	
	public AcidDammage(FOV fov){
		this.fov = fov;
	}

	@Override
	public void update(float dTime) {
		for(int i : fov.ennemies){
			float d = Constants.acidDammage*(dTime/1000f);
  			mSimController.sendMessage(new DammageMessage(i,d));
		}
	}
	
	
}
