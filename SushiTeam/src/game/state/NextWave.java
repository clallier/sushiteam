package game.state;

import game.Constants;
import game.behavior.WaveController;
import game.transition.TimeTransition;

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
