package game.transition;

import engine.fsm.transition.Transition;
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

	
	public void setFov(FOV fov) {
		this.fov = fov;
	}
}
