package game.behavior;

import game.Constants;
import game.Constants.WeaponDrop;
import game.behavior.stim.SpecialModeStim;
import game.behavior.stim.SpeedStim;
import game.behavior.weapon.Weapon;
import game.entity.SushiHero;
import game.entity.WaveController;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.LifeBox;
import game.entity.boxes.StimBox;
import game.entity.boxes.WeaponBox;
import game.factory.WeaponFactory;

import com.badlogic.gdx.math.MathUtils;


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
		SushiHero h = (SushiHero) mSimController.getPlayers().get(player);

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
			int i = MathUtils.random.nextInt(Constants.weapons.size);
			WeaponDrop drop = Constants.weapons.get(i);
			c.setWeapon((Weapon)c.createBehavior(WeaponFactory.createWeapon(drop)));
			addDrop(c);
			break;
		case life:
			LifeBox l = new LifeBox(Constants.healbox);
			addDrop(l);
			break;
		case overdrive:
			StimBox s = new StimBox();
			s.setStim(new SpecialModeStim());
			addDrop(s);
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
