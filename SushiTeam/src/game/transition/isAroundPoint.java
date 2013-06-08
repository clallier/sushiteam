package game.transition;

import com.badlogic.gdx.math.Vector2;

import engine.entity.Entity;
import engine.fsm.transition.Transition;

public class isAroundPoint extends Transition {

	Vector2 point;
	Entity e;
	float error = 0.1f;
	
	public isAroundPoint(Entity e ,Vector2 pos){
		this.e = e;
		point = pos;
	}
	public isAroundPoint(Entity e ){
		this.e = e;
	}
	@Override
	public boolean isVerified() {
		Vector2 p = e.getBody().getPosition();
		return p.dst(point) < error;
	}

	public Vector2 getPoint() {
		return point;
	}

	public void setPoint(Vector2 point) {
		this.point = point;
	}

}
