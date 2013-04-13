package game.behavior.skill;

import engine.behavior.Behavior;

public abstract class Skill extends Behavior{

	float cooldown;
	float time = 0;
	float execTime;
	float exec = -1;

	public void setExecTime(float execTime) {
		this.execTime = execTime;
	}

	public void setCooldown(float cooldown) {
		this.cooldown = cooldown;
	}

	public boolean isUp() {
		return time <= 0;
	}

	public void exec(){
		if(isUp()){
			System.out.println("exec");
			reload();
			execute();
		}
	}

	protected abstract void execute();

	protected abstract void end();

	private void reload(){
		exec = 0;
		time = cooldown;
	}

	@Override
	public void update(float dTime) {
		if(time >= 0){
			time-=dTime;	
		}
		if(exec >= 0){
			if(exec >= execTime){
				end();
				System.out.println("end");
				exec = -1;
			}
			else{
				exec += dTime;
			}
		}
	}

	public boolean isExecuting() {
		return exec >= 0;
	}
}
