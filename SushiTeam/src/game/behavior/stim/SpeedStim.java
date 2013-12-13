package game.behavior.stim;

import engine.render.OrientedAnim;
import game.constants.Models;
import game.message.SpeedStimMsg;

public class SpeedStim extends Stim{
	float speedup = 1.33f;
	
	@Override
	protected void apply() {
		mSimController.sendMessage(new SpeedStimMsg(mEntity.getId(),speedup));
	}
	
	@Override
	protected void remove() {
		mSimController.sendMessage(new SpeedStimMsg(mEntity.getId(),1.0f));
	}
	
	@Override
	public String getText() {
		return "Speed up";
	}

	@Override
	protected void updateApply(float dTime) {
		apply();
	}

	@Override
	public OrientedAnim getTextureName() {
		return Models.speedCrate;
	}
}
