package game.behavior;

import engine.entity.Entity;
import game.behavior.stim.SpecialModeStim;
import game.behavior.stim.SpeedStim;
import game.entity.Hero;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.LifeBox;
import game.entity.boxes.StimBox;

import com.badlogic.gdx.math.MathUtils;


public class MobDropOnDeath extends DropOnDeath {

	public enum dropType{ammo,life,stim,overdrive};
	dropType type;

	public MobDropOnDeath(dropType d){
		this.type = d;
	}

	@Override
	protected void drop() {
		if(mSimController.getPlayers().size == 0)
			return;
		int player = MathUtils.random.nextInt(mSimController.getPlayers().size);
		Hero h = (Hero) mSimController.getPlayers().get(player);

		switch (type) {
		case ammo:
			if(h.getPrimary() != null){
				//Drop ammo
				AmmoBox ammo = new AmmoBox();
				ammo.setAmmo(h.getPrimary().getAmmo().getType());
				addDrop(ammo);
			}else{
				StimBox s = new StimBox();
				s.setStim(new SpeedStim());
			}
			break;
		case life:
			LifeBox l = new LifeBox();
			addDrop(l);
			break;
		case overdrive:
			StimBox s = new StimBox();
			for (Entity e : mSimController.getPlayers()) {
				Hero hero = (Hero) e;
				if(hero.getPrimary()!= null){
					s.setStim(new SpecialModeStim());
					addDrop(s);
					break;
				}
			}
			break;
		case stim:
			s = new StimBox();
			s.setStim(new SpeedStim());
			addDrop(s);
			break;
		default:
			break;
		}     
		super.drop();
	}

}
