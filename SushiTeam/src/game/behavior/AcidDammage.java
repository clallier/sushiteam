package game.behavior;

import engine.behavior.Behavior;
import engine.message.SoundMessage;
import game.Constants;
import game.Sounds;
import game.behavior.collision.FOV;
import game.message.DammageMessage;

public class AcidDammage extends Behavior{
	FOV fov;
	
	public AcidDammage(FOV fov){
		this.fov = fov;
	}
	float time = 750;
	@Override
	public void update(float dTime) {
		for(int i : fov.ennemies){
			float d = Constants.acidDammage*(dTime/1000f);
  			mSimController.sendMessage(new DammageMessage(i,d));
  			time -= dTime;
  			if(time < 0){
  				mSimController.sendMessage(new SoundMessage(Sounds.acid));
  				time = 750;
  			}
		}
	}
	
	
}
