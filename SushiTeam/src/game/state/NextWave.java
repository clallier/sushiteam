package game.state;

import game.behavior.SpawnPoint;
import game.behavior.WaveController;
import game.entity.Mob;
import game.transition.TimeTransition;

import com.badlogic.gdx.math.Rectangle;

public class NextWave extends EntityState{
	
	TimeTransition t;
	
	public NextWave(){
		super();
	}
	
	public NextWave(WaveController control) {
		super(control);
	}

	
	@Override
	public void onEnter() {
		WaveController c = (WaveController) mEntity;
		c.clearWaves();
		System.out.println("NEW WAVE " + c.getWaveId());
		int nbWave = 2;
		for(int i =0;i < nbWave;i++){
			SpawnPoint w = null;
			try {
				w = getSimulation().createTrigger(SpawnPoint.class.getName(), 0, 1, -2);
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			Rectangle area = new Rectangle(0,2*4,1,80-4*4);
			w.init(area, Mob.class.getName(),2, 10);
			c.addWave(w);
		}
		t.setTime(3000); //Transition for this wave
	}

	@Override
	public void onExit() {
		
	}

	@Override
	public void onUpdate(float dTime) {
		// TODO Auto-generated method stub
		
	}

	public void setTransition(TimeTransition t) {
		this.t=t;
	}

}
