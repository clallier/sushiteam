package game.state;

import engine.Entity;
import game.behavior.WaveController;
import game.behavior.consumable.Pheromon;
import game.behavior.consumable.TurretKit;
import game.behavior.weapon.DualGun;
import game.behavior.weapon.FlameThrower;
import game.behavior.weapon.Laser;
import game.behavior.weapon.MineLauncher;
import game.behavior.weapon.MiniGun;
import game.behavior.weapon.RocketLauncher;
import game.behavior.weapon.SMG;
import game.behavior.weapon.Shotgun;
import game.behavior.weapon.Weapon;
import game.entity.Hero;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.ConsoBox;
import game.entity.boxes.WeaponBox;
import game.transition.TimeTransition;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

public class NextWave extends EntityState{

	Array<String> weapons = new Array<String>();
	Array<String> conso = new Array<String>();
	TimeTransition t;

	public NextWave(){
		super();
		weapons.add(DualGun.class.getName());
		weapons.add(SMG.class.getName());
		weapons.add(MiniGun.class.getName());
		weapons.add(Shotgun.class.getName());
		weapons.add(FlameThrower.class.getName());
		weapons.add(Laser.class.getName());
		weapons.add(RocketLauncher.class.getName());

		conso.add(Pheromon.class.getName());
		conso.add(MineLauncher.class.getName());
		
		//TODO Life, barrier,mine,revive
	}

	public NextWave(WaveController control) {
		super(control);
		weapons.add(DualGun.class.getName());
		weapons.add(SMG.class.getName());
		weapons.add(MiniGun.class.getName());
		weapons.add(Shotgun.class.getName());
		weapons.add(FlameThrower.class.getName());
		weapons.add(Laser.class.getName());
		weapons.add(RocketLauncher.class.getName());

		conso.add(Pheromon.class.getName());
		conso.add(TurretKit.class.getName());
		//TODO Life, barrier,mine,revive

	}


	@Override
	public void onEnter() {
		WaveController c = (WaveController) mEntity;
		try {
			drop(c.getWaveId());
		} catch (InstantiationException e1) {
			e1.printStackTrace();
		} catch (IllegalAccessException e1) {
			e1.printStackTrace();
		} catch (ClassNotFoundException e1) {
			e1.printStackTrace();
		}
		System.out.println("NEW WAVE " + c.getWaveId());
		c.next();

		t.setTime(15000); //Transition for this wave
	}
	
	int cycle = 10;
	public enum Drop {Ammo,Conso,Turret,Weapon};

	private void drop(int i) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		double r = MathUtils.random.nextDouble();
		WaveController c = (WaveController) mEntity;
		if(c.isBoss()){
			if(r >= 0.9f){
				drop(Drop.Turret);
			}else
				drop(Drop.Weapon);
		}else{
			if(r >= 0.99){
				drop(Drop.Weapon);
				return;
			}
		
			if(r >= 0.95){
				return;
			}
			float s = 0.95f-2*(1.0f/c.getCycle());
			if(r >=(s)){
				drop(Drop.Conso);
				return;
			}
			drop(Drop.Ammo);
			return;
		}
	}


	public void drop(Drop d) throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		int x = MathUtils.random.nextInt(80);
		int y = MathUtils.random(70)+5;
		switch (d) {
		case Ammo:
			AmmoBox a = getSimulation().createEntity(AmmoBox.class.getName(), x, y);
			Array<Entity> players = getSimulation().getPlayers();
			Hero h = (Hero) players.get(MathUtils.random(players.size-1));
			a.setAmmo(h.getPrimary().getAmmo().getType());
			break;
		case Conso:
			ConsoBox b = getSimulation().createEntity(ConsoBox.class.getName(), x, y);
			b.setWeapon((Weapon) b.createBehavior(conso.get(MathUtils.random.nextInt(conso.size))));
			break;
		case Weapon:
			WeaponBox c = getSimulation().createEntity(WeaponBox.class.getName(), x, y);
			c.setWeapon((Weapon)c.createBehavior(weapons.get(MathUtils.random.nextInt(weapons.size))));
			break;
		case Turret:
			ConsoBox t = getSimulation().createEntity(ConsoBox.class.getName(), x, y);
			t.setWeapon((Weapon) t.createBehavior(TurretKit.class.getName()));
			break;
		default:
			break;
		}
	}


	@Override
	public void onExit() {

	}

	@Override
	public void onUpdate(float dTime) {
		// TODO Auto-generated method stub

	}

	public void setTransition(TimeTransition t) {
		this.t=t;
	}

}
