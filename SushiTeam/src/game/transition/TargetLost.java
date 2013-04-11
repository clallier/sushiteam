package game.transition;

import engine.fsm.State;
import engine.fsm.Transition;

public class TargetLost extends Transition {

	@Override
	public boolean isVerified() {
		System.out.println("checking target lost");

		return false;
	}

	@Override
	public void exec(State src, State target) {
		// TODO Auto-generated method stub
		
	}

}
