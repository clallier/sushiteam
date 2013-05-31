package game.behavior;

import engine.behavior.Behavior;
import game.Constants;
import game.behavior.collision.FOV;
import game.message.SpeedStimMsg;

public class HasteAura extends Behavior{
	FOV fov;
	public HasteAura(FOV fov){
		this.fov = fov;
	}
	@Override
	public void update(float dTime) {
		for (Integer e : fov.allied) {
			sendMessage(new SpeedStimMsg(e, Constants.HasteAuraSpeed));
		}
	}

}
