package game.state;

import engine.Entity;
import engine.message.SoundMessage;
import game.Ammo.AmmoType;
import game.Constants;
import game.Sounds;
import game.SushiGame;
import game.behavior.WaveController;
import game.behavior.consumable.TurretKit;
import game.behavior.weapon.Weapon;
import game.entity.Hero;
import game.entity.boxes.AmmoBox;
import game.entity.boxes.ConsoBox;
import game.entity.boxes.WeaponBox;
import game.transition.TimeTransition;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

public class NextWave extends EntityState{

	TimeTransition t;
	
	public NextWave(){
		super();
	}


	public NextWave(WaveController control) {
		super(control);
	}


	@Override
	public void onEnter() {
		WaveController c = (WaveController) mEntity;
		System.out.println("NEW WAVE " + c.getWaveId());
		c.next();
		t.setTime(Constants.waveTransition); //Transition for this wave
	}

	int cycle = 10;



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
