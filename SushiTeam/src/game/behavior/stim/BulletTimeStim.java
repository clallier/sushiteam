package game.behavior.stim;

import game.entity.Hero;
import game.message.SpeedStimMsg;
public class BulletTimeStim extends Stim{
	float slow = 0.33f;

	@Override
	protected void apply() {
		mSimController.sendMessage(new SpeedStimMsg(-1,slow));
		mSimController.sendMessage(new SpeedStimMsg(mEntity.getId(),1));
		Hero h = (Hero) mEntity;
		if(h.getPrimary() != null){
			h.getPrimary().setUseAmmo(false);
			
			h.getPrimary().setShotPerSec(h.getPrimary().getShotPerSec()*2);
		}

	}

	@Override
	protected void remove() {
		mSimController.sendMessage(new SpeedStimMsg(-1,1.0f));
		Hero h = (Hero) mEntity;
		if(h.getPrimary() != null){
			h.getPrimary().setUseAmmo(true);
			h.getPrimary().setShotPerSec(h.getPrimary().getShotPerSec());
		}
	}

	@Override
	public String getText() {
		return "Bullet time";
	}
	
}
