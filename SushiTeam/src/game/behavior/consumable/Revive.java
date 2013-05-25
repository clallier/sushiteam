package game.behavior.consumable;

import engine.Entity;
import game.Textures;
import game.behavior.tags.KO;
import game.message.DammageMessage;

public class Revive extends Consumable{

	public Revive() {
		weaponTexture = Textures.GUIrevive;
	}
	
	@Override
	protected boolean use() {
		for (Entity e : mSimController.getPlayers()) {
			if(e.hasBehaviour(KO.class)){
				e.removeBehavior(KO.class);
				mSimController.sendMessage(new DammageMessage(e.getId(), -50));
				return true;
			}
		}
		return false;
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		if(mEntity.hasBehaviour(KO.class))
			fire();
	}

	@Override
	public String getName() {
		return "Defibrilator";
	}
	
}
