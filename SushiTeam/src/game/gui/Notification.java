package game.gui;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import engine.SimulationController;
import game.behavior.Acceleration;
import game.behavior.Temporary;

public class Notification extends Entity{
	private String text;
	
	public Notification(String s){
		this.text = s;
	}
	
	@Override
	protected void initFixture() {
	}

	@Override
	public void init(int id, SimulationController simController, Vector2 pos) {
		super.init(id, simController, pos);
		getBody().setTransform(pos, 0);
		getBody().setLinearVelocity(new Vector2(0,10));
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		Acceleration a = (Acceleration) createBehavior(new Acceleration());
		a.setAngle(MathUtils.PI/2);
		createBehavior(new NotifText(text));
		Temporary t = (Temporary)createBehavior(new Temporary());
		t.setTimer(2000);
	}
	
}
