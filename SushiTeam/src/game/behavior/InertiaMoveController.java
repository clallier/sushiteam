package game.behavior;

import com.badlogic.gdx.math.Vector2;

import engine.message.ShowAnimation;

public class InertiaMoveController extends MoveController{

	private float acc = 1000;

	@Override
	public void update(float dTime) {
		if(dir.x != 0 || dir.y != 0){
			mSimController.sendMessage(new ShowAnimation(mEntity.getId(), "running",-1));
		}
		else{
			mSimController.sendMessage(new ShowAnimation(mEntity.getId(), "default",-1));
		}
		mEntity.getBody().applyForceToCenter(dir.scl(acc),true);
		Vector2 v = mEntity.getBody().getLinearVelocity();
		v.limit(speed);
		mEntity.getBody().setLinearVelocity(v);
	}
	
}
