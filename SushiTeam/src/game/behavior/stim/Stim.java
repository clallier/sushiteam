package game.behavior.stim;

import engine.Entity;
import engine.OrientedAnim;
import engine.SimulationController;
import game.Constants;
import game.behavior.Temporary;

public abstract class Stim extends Temporary{
	boolean applied;
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		setTimer(Constants.stimTimer);
		applyStim();
	}
	
	public void applyStim(){
		applied = true;
		apply();
	}

	protected abstract void apply();
	
	protected abstract void updateApply(float dTime);

	protected abstract void remove();
	
	@Override
	protected void onTimerEnd() {
		remove();
		mEntity.removeBehavior(this);
	}
	
	@Override
	public void update(float dTime) {
		if(applied){
			updateApply(dTime);
			super.update(dTime); //Decrement timer;
		}
	}


	public String getText() {
		return "Stim";
	}

	public abstract OrientedAnim getTextureName();
}
