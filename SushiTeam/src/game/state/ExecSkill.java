package game.state;

import game.behavior.skill.Skill;

public class ExecSkill extends EntityState{
	
	Skill s;
	
	public void setSkill(Skill w) {
		this.s = w;
	}
	
	@Override
	public void onEnter() {
		s.exec();
	}

	@Override
	public void onExit() {

	}

	@Override
	public void onUpdate(float dTime) {
		
	}

}
