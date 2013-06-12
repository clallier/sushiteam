package game.behavior.stim;

import engine.render.OrientedAnim;
import game.Models;
import game.entity.Hero;
public class SpecialModeStim extends Stim{

	@Override
	protected void apply() {
		Hero h = (Hero) mEntity;
		if(h.getPrimary() != null){
			h.getPrimary().setUseAmmo(false);
			h.getPrimary().specialOn();
		} 	
		h.backup.specialOn();

	}

	@Override
	protected void remove() {
		Hero h = (Hero) mEntity;
		if(h.getPrimary() != null){
			h.getPrimary().setUseAmmo(true);
			h.getPrimary().specialOff();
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
