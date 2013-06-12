package game.state;

import engine.entity.Entity;

public class Rotate extends EntityState{
	


	public Rotate(Entity e,float alpha,float a0){
		super(e);

	}
	
	@Override
	public void onEnter() {
		super.onEnter();
	//q	mEntity.getBody().setAngularVelocity(-w);
	}

	@Override
	public void onExit() {

	}

	@Override
	public void onUpdate(float dTime) {
//		float a = mEntity.getBody().getAngle();
//		if(a-a0 >= alpha/2){
//			mEntity.getBody().setAngularVelocity(-w);
//		}
//		if(a0-a >= alpha/2){
//			mEntity.getBody().setAngularVelocity(w);
//		}
	}

}
