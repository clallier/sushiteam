package game.transition;

import engine.fsm.State;
import engine.fsm.Transition;
import game.behavior.WaveController;

public class WavesOver extends Transition{
	WaveController controller;
	
	public WavesOver(){
		super();
	}
	
	public WavesOver(WaveController controller){
		super();
		this.controller = controller;
	}
	
	@Override
	public boolean isVerified() {
		return controller.areWavesOver();
	}

	@Override
	public void exec(State src, State target) {
		// TODO Auto-generated method stub
		
	}

}
