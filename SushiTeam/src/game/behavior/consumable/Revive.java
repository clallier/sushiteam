package game.behavior.consumable;

import engine.entity.Entity;
import engine.message.PlaySound;
import game.behavior.Dammageable;
import game.constants.Constants;
import game.constants.Sounds;
import game.constants.Textures;
import game.entity.SushiHero;
import game.message.DammageMessage;

public class Revive extends Consumable{

	public Revive() {
		super();
		weaponTexture = Textures.GUIrevive;
	}

	@Override
	protected boolean use() {
		for (Entity e : mSimController.getPlayers()) {
				mSimController.sendMessage(new DammageMessage(e.getId(), -50,-1));
				mSimController.sendMessage(new PlaySound(Sounds.take));
				return true;
		}

		if (mEntity.hasBehaviour(Dammageable.class)) {
			SushiHero h = (SushiHero) mEntity;
			if(h != null && h.dammageable.getRatio() < 1){
				h.dammageable.hit(-Constants.HeroHp,-1);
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
			if(e.getBody().isActive() == false){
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
		if(mEntity.getBody().isActive() == false)
			fire();
	}

	@Override
	public String getName() {
		return "Defibrilator \n(+10hp)";
	}

}
