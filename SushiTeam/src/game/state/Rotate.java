package game.state;

import engine.entity.Entity;

public class Rotate extends EntityState{
	
	private float alpha;
	private float a0;
	private float w = 1;

	public Rotate(Entity e,float alpha,float a0){
		super(e);
		this.alpha = alpha;
		this.a0 = a0;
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
