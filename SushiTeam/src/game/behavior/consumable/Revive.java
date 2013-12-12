package game.behavior.consumable;

import engine.entity.Entity;
import game.behavior.Dammageable;
import game.behavior.tags.KO;
import game.constants.Constants;
import game.constants.Textures;
import game.entity.SushiHero;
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
				mSimController.sendMessage(new DammageMessage(e.getId(), -50,-1));
				return true;
			}
		}

		if (mEntity.hasBehaviour(Dammageable.class)) {
			SushiHero h = (SushiHero) mEntity;
			if(h != null && h.dammageable.getRatio() < 1){
				h.dammageable.hit(-Constants.heroHp,-1);
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean canFire() {
		if(!super.canFire())
			return false;
		for (Entity e : mSimController.getPlayers()) {
			if(e.hasBehaviour(KO.class)){
				return true;
			}
		}
		if (mEntity.hasBehaviour(Dammageable.class)) {
			SushiHero h = (SushiHero) mEntity;
			if(h != null && h.dammageable.getRatio() < 1){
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
		return "Defibrilator \n(+10hp)";
	}

}
