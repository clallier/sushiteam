package game.behavior;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;

public class Acceleration extends Behavior{

	float acc = 10;

	public void setAcc(float acc){
		this.acc =acc;
	}
	
	@Override
	public void update(float dTime) {
		float a = mEntity.getBody().getAngle();
		Vector2 f = new Vector2(acc*MathUtils.cos(a),acc*MathUtils.sin(a));
		mEntity.getBody().applyForceToCenter(f, true);
	}

}
