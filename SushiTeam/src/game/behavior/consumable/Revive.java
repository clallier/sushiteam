package game.behavior.consumable;

import engine.Entity;
import game.message.DammageMessage;

public class Revive extends Consumable{

	@Override
	protected boolean use() {
		for (Entity e : mSimController.getPlayers()) {
			if(e.hasBehavior(KO.class)){
				e.removeBehavior(KO.class);
				mSimController.sendMessage(new DammageMessage(e.getId(), -50));
				return true;
			}
		}
		return false;
	}

}
