package game.transition;

import com.sun.org.apache.bcel.internal.generic.ISUB;

import engine.fsm.State;
import engine.fsm.Transition;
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
		System.out.println(skill.toString() + " " + skill.isUp());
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
