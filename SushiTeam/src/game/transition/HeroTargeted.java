package game.transition;

import engine.fsm.state.State;
import engine.fsm.transition.Transition;
import game.state.StickTarget;

public class HeroTargeted extends Transition{

	private StickTarget stick;

	public HeroTargeted(StickTarget stick) {
		this.stick = stick;
	}

	@Override
	public boolean isVerified() {
		return stick.targetHero();
	}

	@Override
	public void exec(State src, State target) {
		
	}

}
