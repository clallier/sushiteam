package game.transition;

import engine.fsm.State;
import engine.fsm.Transition;
import game.behavior.skill.Skill;

public class OnCooldown extends Transition{
	
	Skill s;
	
	
	public OnCooldown(){
		super();
	}
	
	public OnCooldown(Skill skill) {
		this.s = skill;
	}
	
	@Override
	public boolean isVerified() {
		return !s.isExecuting() && !s.isUp();
	}

	public Skill getS() {
		return s;
	}

	public void setS(Skill s) {
		this.s = s;
	}

	@Override
	public void exec(State src, State target) {
		System.out.println(s + " on cd " );
	}

}
