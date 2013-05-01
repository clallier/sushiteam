package game.state;

import engine.Entity;
import game.behavior.skill.Skill;

public class ExecSkill extends EntityState{
	
	Skill s;
	public ExecSkill(){
		super();
	}
	
	public ExecSkill(Entity e,Skill s) {
		super(e);
		this.s = s;
	}
	
	public Skill getSkill() {
		return s;
	}

	public void setSkill(Skill w) {
		this.s = w;
	}
	
	@Override
	public void onEnter() {
		if(s != null)
			s.exec();	
	}

	@Override
	public void onExit() {

	}

	@Override
	public void onUpdate(float dTime) {
		
	}

}
