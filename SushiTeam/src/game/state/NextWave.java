package game.state;

import engine.Entity;
import engine.message.SoundMessage;
import game.Ammo.AmmoType;
import game.Sounds;
import game.SushiGame;
import game.behavior.WaveController;
import game.behavior.consumable.Barricade;
import game.behavior.consumable.MineLauncher;
import game.behavior.consumable.Pheromon;
import game.behavior.consumable.Revive;
import game.behavior.consumable.TurretKit;
import game.behavior.weapon.DualGun;
import game.behavior.weapon.FlameThrower;
import game.behavior.weapon.Laser;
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
		initDrops();
	}

	float nWDrop = 0.01f, bWDrop = 0.9f,nCDrop,bCDrop = 0.1f;

	private void initDrops() {
		weapons.add(DualGun.class.getName());
		weapons.add(SMG.class.getName());
		weapons.add(MiniGun.class.getName());
		weapons.add(FlameThrower.class.getName());
		weapons.add(Laser.class.getName());
		weapons.add(RocketLauncher.class.getName());
		weapons.add(Shotgun.class.getName());
		conso.add(TurretKit.class.getName());

		conso.add(Pheromon.class.getName());
//		conso.add(Revive.class.getName());
//		conso.add(Barricade.class.getName());
//		conso.add(MineLauncher.class.getName());
		WaveController c = (WaveController) mEntity;
		bCDrop = (1f/c.getCycle());
	}

	public NextWave(WaveController control) {
		super(control);
		initDrops();
	}


	@Override
	public void onEnter() {
		WaveController c = (WaveController) mEntity;
		try {
			if(!SushiGame.simulate)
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
		WaveController c = (WaveController) mEntity;
		switch (c.getWaveId()){
		case 1:		
			drop(Drop.Weapon);
			return;
		case 2:
			drop(Drop.Conso);
			return;
		case 3:
			drop(Drop.Conso);
			return;
		case 4:
			drop(Drop.Conso);
			return;
		}
		double r = MathUtils.random.nextDouble();
		if(c.isBoss()){
			float drop = 1-bCDrop;
			if(r >= drop){
				drop(Drop.Turret);
			}else
				drop(Drop.Weapon);
		}else{
			float drop = 1-nWDrop;
			if(r >= drop){
				drop(Drop.Weapon);
				return;
			}
			drop -= nCDrop;
			if(r >=(drop)){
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
			if(h.getPrimary() != null)
				a.setAmmo(h.getPrimary().getAmmo().getType());
			else
				a.setAmmo(AmmoType.Bullet);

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
		getSimulation().sendMessage(new SoundMessage(Sounds.drop));
	}


	@Override
	public void onExit() {

	}

	@Override
	public void onUpdate(float dTime) {
	}

	public void setTransition(TimeTransition t) {
		this.t=t;
	}

}
