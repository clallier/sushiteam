package game.transition;

import engine.fsm.State;
import engine.fsm.Transition;

public class AlwaysTrue extends Transition{

	@Override
	public boolean isVerified() {
		return true;
	}

	@Override
	public void exec(State src, State target) {
		// TODO Auto-generated method stub
		
	}

}
