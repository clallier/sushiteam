package game.transition;

import engine.fsm.State;
import engine.fsm.Transition;
import game.behavior.skill.Skill;

public class CooldownReady extends Transition{
	Skill skill;
	@Override
	public boolean isVerified() {
		return skill.isUp();
	}

	@Override
	public void exec(State src, State target) {
		
	}

	public void setSkill(Skill skill) {
		this.skill = skill;
	}

}
