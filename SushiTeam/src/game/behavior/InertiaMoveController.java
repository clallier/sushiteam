package game.behavior;

import com.badlogic.gdx.math.Vector2;

import engine.message.ShowAnimation;

public class InertiaMoveController extends MoveController{

	public float acc = 10000f;

	@Override
	public void update(float dTime) {
		if(dir.x != 0 || dir.y != 0){
			mSimController.sendMessage(new ShowAnimation(mEntity.getId(), "running",-1));
		}
		else{
			mSimController.sendMessage(new ShowAnimation(mEntity.getId(), "default",-1));
		}
		Vector2 f = dir.cpy().scl(acc);
		mEntity.getBody().applyForceToCenter(f,true);
		Vector2 v = mEntity.getBody().getLinearVelocity();
		v.limit(speed);
		mEntity.getBody().setLinearVelocity(v);
	}
	
	
	public void setAcc(float acc) {
		this.acc = acc;
	}
}
