package game.transition;

import engine.fsm.State;
import engine.fsm.Transition;

public class TimeTransition extends Transition{
	
	float time = 2000;
	float t = time;
	
	public void setTime(float time){
		this.time = t;
		t = time;
	}
	
	public TimeTransition(){
		super();
	}
	
	public TimeTransition(float t){
		super();
		setTime(t);
	}
	
	@Override
	public boolean isVerified() {
		return t <= 0;
	}
	
	@Override
	public void update(float dTime) {
		t -= dTime;
		System.out.println(t);
	}
	
	@Override
	public void exec(State src, State target) {
		
	}
}
