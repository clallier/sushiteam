package game.behavior;

import com.badlogic.gdx.math.Vector2;

import engine.behavior.Behavior;

public class MoveRight extends Behavior {

	@Override
	public void update(float dTime) {
		Vector2 v = mEntity.getBody().getPosition();
		v.x+= 0.2f;
		mEntity.getBody().setTransform(v, 0.0f);
	}

}
