package game.scene;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.gui.VolumeWidget;
import engine.scene.Scene;
import game.gui.IntroScreen;

public class Splash extends Scene{
	
	public Splash(SimulationController c) {
		super(c);
	}

	@Override
	public void onStart(Vector2 pos) {
		getSim().registerEntity(new VolumeWidget(),  new Vector2());
		getSim().registerEntity(new IntroScreen(), new Vector2());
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
