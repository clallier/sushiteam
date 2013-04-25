package game.state;

import engine.Entity;
import game.behavior.SpawnPoint;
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
import game.entity.Mob;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.ConsoBox;
import game.entity.boxes.WeaponBox;
import game.transition.TimeTransition;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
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
		c.clearWaves();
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
		int nbWave =1;
		for(int i =0;i < nbWave;i++){
			SpawnPoint w = null;
			try {
				w = getSimulation().createTrigger(SpawnPoint.class.getName(), 0, 1, -2);
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			Rectangle area = new Rectangle(0,2*4,1,80-4*4);
			w.init(area, Mob.class.getName(),2, 10);
			c.addWave(w);
		}
		t.setTime(3000); //Transition for this wave
	}
	
	int cycle = 10;
	public enum Drop {Ammo,Conso,Turret,Weapon};

	private void drop(int i) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
		double r = MathUtils.random.nextDouble();
		if(i%cycle == 0){
			if(r >= 0.9f){
				drop(Drop.Turret);
			}else
				drop(Drop.Weapon);
		}else{
			if(r >= 0){
				drop(Drop.Weapon);
				return;
			}
		
			if(r >= 0.95){
				return;
			}
			if(r >=(0.95-cycle/100f)){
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
