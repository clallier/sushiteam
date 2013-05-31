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
			fov.sendMessage(new DammageMessage(i,Constants.acidDammage*dTime/1000f));
		}
	}
	
	
}
