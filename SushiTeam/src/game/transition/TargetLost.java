package game.transition;

import engine.fsm.State;
import engine.fsm.Transition;
import game.behavior.collision.FOV;

public class TargetLost extends Transition {
	private FOV fov;
	
	
	public TargetLost(){
		super();
	}
	
	public TargetLost(FOV fov){
		this.fov = fov;
	}
	
	@Override
	public boolean isVerified() {
		return !fov.hasTarget();
	}

	public FOV getFov() {
		return fov;
	}

	public void setFov(FOV fov) {
		this.fov = fov;
	}

	@Override
	public void exec(State src, State target) {
		// TODO Auto-generated method stub
		
	}

}
