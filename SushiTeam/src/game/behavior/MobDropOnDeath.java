package game.behavior;

import game.behavior.stim.SpecialModeStim;
import game.behavior.stim.SpeedStim;
import game.entity.Hero;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.LifeBox;
import game.entity.boxes.StimBox;

import com.badlogic.gdx.math.MathUtils;


public class MobDropOnDeath extends DropOnDeath {

	@Override
	protected void drop() {
		if(mSimController.getPlayers().size == 0)
			return;
		int player = MathUtils.random.nextInt(mSimController.getPlayers().size);
		Hero h = (Hero) mSimController.getPlayers().get(player);

		if(MathUtils.randomBoolean() && h.getPrimary() != null){
			//Drop ammo
			AmmoBox ammo = new AmmoBox();
			ammo.setAmmo(h.getPrimary().getAmmo().getType());
			addDrop(ammo);
		}else
			if(MathUtils.randomBoolean()){
				//Drop life
				LifeBox l = new LifeBox();
				addDrop(l);
			}else{
				//Drop stim
				StimBox s = new StimBox();
				if(MathUtils.randomBoolean())
					s.setStim(new SpeedStim());
				else
					if(h.getPrimary() != null ){
						s.setStim(new SpecialModeStim());
						addDrop(s);
					}
			}
		super.drop();
	}

}
