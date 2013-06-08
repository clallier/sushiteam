package game.behavior;

import engine.entity.Entity;
import game.Constants;
import game.Constants.WeaponDrop;
import game.behavior.stim.SpecialModeStim;
import game.behavior.stim.SpeedStim;
import game.behavior.weapon.Weapon;
import game.entity.Hero;
import game.entity.WaveController;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.LifeBox;
import game.entity.boxes.StimBox;
import game.entity.boxes.WeaponBox;
import game.factory.WeaponFactory;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;


public class MobDropOnDeath extends DropOnDeath {

	public enum dropType{ammo,life,stim,overdrive, weapon};
	public dropType type;
	public WaveController w;

	public MobDropOnDeath(WaveController wave, dropType d){
		this.type = d;
		this.w = wave;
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
		case weapon:
			int wid = w.getWaveId()/Constants.waveCycle;
			wid = Math.min(wid, Constants.weaponsTiers.size-1);
			WeaponBox c = new WeaponBox();
			Array<WeaponDrop> we = Constants.weaponsTiers.get(wid);
			WeaponDrop drop = we.get(MathUtils.random.nextInt(we.size));
			c.setWeapon((Weapon)c.createBehavior(WeaponFactory.createWeapon(drop)));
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
