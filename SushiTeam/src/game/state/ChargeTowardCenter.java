package game.state;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

import engine.entity.Entity;
import game.constants.Constants;

public class ChargeTowardCenter extends ChargeTo{

	public ChargeTowardCenter(Entity e) {
		super(e);
		pos = new Vector2();
	}

	@Override
	public void onEnter() {
		super.onEnter();
		newDir();
	}
	
	public void newDir(){
		pos.x = Constants.worldw/2;
		pos.y = Constants.worldh/2;
		Vector2 c = mEntity.getBody().getPosition();
		float a = MathUtils.atan2(pos.y-c.y, pos.x-c.x); //Angle of the trajectory;
		float d = 20*MathUtils.random();
		pos.add(d*MathUtils.cos(a),d*MathUtils.sin(a));
	}
	
	@Override
	public void onUpdate(float dTime) {
		super.onUpdate(dTime);
		Vector2 c = mEntity.getBody().getPosition();
		if(pos.dst(c) < 0.1f){
			newDir();
		}
	}
}
