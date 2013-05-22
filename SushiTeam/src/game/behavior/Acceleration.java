package game.behavior;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import engine.SimulationController;
import engine.behavior.Behavior;

public class Acceleration extends Behavior{

	float acc = 20;
	private float a;

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		 a = mEntity.getBody().getAngle();
	}
	
	public void setAcc(float acc){
		this.acc =acc;
	}
	
	public void setAngle(float a){
		this.a = a;
	}
	
	@Override
	public void update(float dTime) {
		Vector2 f = new Vector2(acc*MathUtils.cos(a),acc*MathUtils.sin(a));
		mEntity.getBody().applyForceToCenter(f);
	}

}
