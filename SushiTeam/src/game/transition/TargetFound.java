package game.transition;

import engine.fsm.State;
import engine.fsm.Transition;
import game.entity.FOV;

public class TargetFound extends Transition{
	

	private FOV fov;
	@Override
	public boolean isVerified() {
		System.out.println("checking target found");
		return fov != null && fov.hasTarget();
	}

	@Override
	public void exec(State src, State target) {
		// TODO Auto-generated method stub
	}
	
	public void setFov(FOV fov) {
		this.fov = fov;
	}
}
