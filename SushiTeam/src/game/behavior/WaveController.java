package game.behavior;

import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.fsm.FSM;

public class WaveController extends Entity {
	Array<Wave> waves;

	@Override
	protected void initFixture() {
		
	}

	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		
		FSMBehaviour fsmb =createBehavior(FSMBehaviour.class.getName());		
		FSM fsm = fsmb.getFsm();
		
	}


	public boolean areWavesOver() {
		for (Wave w  : waves) {
			if(!w.isOVer())
				return false;
		}
		return true;
	}

}
