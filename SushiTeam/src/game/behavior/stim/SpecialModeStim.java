package game.behavior.stim;

import engine.render.OrientedAnim;
import game.constants.Models;
import game.entity.SushiHero;
public class SpecialModeStim extends Stim{

	@Override
	protected void apply() {
		SushiHero h = (SushiHero) mEntity;
		if(h.getCurrentWeapon() != null){
			h.getCurrentWeapon().setUseAmmo(false);
			h.getCurrentWeapon().specialOn();
		} 	
		h.backup.specialOn();

	}

	@Override
	protected void remove() {
		SushiHero h = (SushiHero) mEntity;
		if(h.getCurrentWeapon() != null){
			h.getCurrentWeapon().setUseAmmo(true);
			h.getCurrentWeapon().specialOff();
		}
		h.backup.specialOff();

	}

	@Override
	public String getText() {
		return "weapon overdrive";
	}

	@Override
	protected void updateApply(float dTime) {
		apply();
	}

	@Override
	public OrientedAnim getTextureName() {
		return Models.quadCrate;
	}
	
}
