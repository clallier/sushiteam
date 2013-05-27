package game.behavior.stim;

import game.Textures;
import game.entity.Hero;
public class SpecialModeStim extends Stim{
	float slow = 0.33f;

	@Override
	protected void apply() {
		Hero h = (Hero) mEntity;
		if(h.getPrimary() != null){
			h.getPrimary().setUseAmmo(false);
			h.getPrimary().specialOn();
		}
	}

	@Override
	protected void remove() {
		Hero h = (Hero) mEntity;
		if(h.getPrimary() != null){
			h.getPrimary().setUseAmmo(true);
			h.getPrimary().setShotPerSec(h.getPrimary().getShotPerSec());
			h.getPrimary().specialOff();
		}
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
	public String getTextureName() {
		return Textures.quadCrate;
	}
	
}
