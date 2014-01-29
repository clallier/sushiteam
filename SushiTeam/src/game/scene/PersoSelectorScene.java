package game.scene;

import com.badlogic.gdx.math.Vector2;

import engine.SimulationController;
import engine.scene.Scene;
import game.entity.PersoSelector;

public class PersoSelectorScene extends Scene {

	public PersoSelectorScene(SimulationController c) {
		super(c);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void onStart(Vector2 pos) {
		getSim().registerEntity(new PersoSelector(), pos);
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
