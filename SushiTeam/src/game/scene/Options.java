package game.scene;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.gui.VolumeWidget;
import engine.scene.Scene;
import game.entity.ControlConfigurator;

public class Options extends Scene{

	public Options(SimulationController c) {
		super(c);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void onStart(Vector2 pos) {
		getSim().registerEntity(new VolumeWidget(), pos);
		getSim().registerEntity(new ControlConfigurator(), pos);
	}

	@Override
	public void onPause() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onResume() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onStop() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onUpdate(float dt) {
		// TODO Auto-generated method stub
		
	}


}
