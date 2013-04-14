package game.transition;

import engine.fsm.State;
import engine.fsm.Transition;
import game.behavior.collision.FOV;

public class TargetFound extends Transition{
	

	private FOV fov;
	
	public TargetFound(){
		super();
	}
	
	public TargetFound(FOV fov){
		this.fov = fov;
	}
	
	@Override
	public boolean isVerified() {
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
