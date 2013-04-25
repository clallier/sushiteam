package game.behavior;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.Entity;
import engine.SimulationController;
import engine.fsm.FSM;
import game.state.ControlWaves;
import game.state.NextWave;
import game.state.Wait;
import game.transition.AlwaysTrue;
import game.transition.TimeTransition;
import game.transition.WavesOver;

public class WaveController extends Entity {
	Array<SpawnPoint> waves = new Array<SpawnPoint>();

	int id = 0;
	
	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
	}
	
	@Override
	protected void initFixture() {
		
	}

	
	public void next() {
	}
	
	public Array<SpawnPoint> getWaves() {
		return waves;
	}

	public void clearWaves(){
		waves.clear();
		id++;
	}
	
	public void addWave(SpawnPoint w){
		waves.add(w);
	}

	public int getWaveId(){
		return id;
	}
	
	@Override
	protected void initActions() throws InstantiationException,
			IllegalAccessException, ClassNotFoundException {
		super.initActions();
		FSMBehaviour fsmb =createBehavior(FSMBehaviour.class.getName());		
		FSM fsm = fsmb.getFsm();
		ControlWaves c = (ControlWaves) fsm.createState(new ControlWaves(this));
		Wait w = (Wait) fsm.createState(new Wait());
		NextWave n = (NextWave) fsm.createState(new NextWave(this));
		
		fsm.createTransition(new WavesOver(this), c.getId(),w.getId());
		TimeTransition t = (TimeTransition) fsm.createTransition(new TimeTransition(2000),w.getId(),n.getId());
		n.setTransition(t);
		fsm.createTransition(new AlwaysTrue(), n.getId(), c.getId());
	}


	public boolean areWavesOver() {
		for (SpawnPoint w  : waves) {
			if(!w.isOVer())
				return false;
		}
		return true;
	}

}
