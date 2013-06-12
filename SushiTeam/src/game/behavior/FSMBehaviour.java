package game.behavior;

import engine.SimulationController;
import engine.behavior.Behavior;
import engine.entity.Entity;
import engine.fsm.FSM;

public class FSMBehaviour extends Behavior {
	private FSM fsm;

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		this.fsm = new FSM(simController);
	}

	@Override
	public void update(float dTime) {
		fsm.update(dTime);
	}

	public FSM getFsm() {
		return fsm;
	}
	
}
