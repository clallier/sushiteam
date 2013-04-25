package game.transition;

import engine.fsm.State;
import engine.fsm.Transition;
import game.behavior.WaveController;

public class WavesOver extends Transition{
	WaveController controller;
	
	@Override
	public boolean isVerified() {
		return controller.areWavesOver();
	}

	@Override
	public void exec(State src, State target) {
		// TODO Auto-generated method stub
		
	}

}
