package game.transition;

import engine.fsm.state.State;
import engine.fsm.transition.Transition;
import game.behavior.skill.Skill;

public class CooldownReady extends Transition{
	Skill skill;
	
	public CooldownReady(){
		super();
	}
	
	public CooldownReady(Skill skill) {
		this.skill = skill;
	}

	@Override
	public boolean isVerified() {
		if(skill == null)
			return false;
		return skill.isUp();
	}

	@Override
	public void exec(State src, State target) {

	}

	public void setSkill(Skill skill) {
		this.skill = skill;
	}

}
