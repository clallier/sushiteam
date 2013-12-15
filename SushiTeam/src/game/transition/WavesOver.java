package game.transition;

import engine.fsm.state.State;
import engine.fsm.transition.Transition;
import game.entity.WaveController;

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
		return controller.areSubwavesOver();
	}

	@Override
	public void exec(State src, State target) {
		// TODO Auto-generated method stub
		
	}

}
