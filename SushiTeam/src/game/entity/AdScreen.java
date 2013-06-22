package game.entity;

import engine.entity.Entity;

public class AdScreen extends Entity{
	
	private float ttl;
	private Runnable callback;

	public AdScreen(float ttl,Runnable callback){
		this.ttl = ttl;
		this.callback = callback;
	}

	@Override
	protected void initFixture() {
		
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		mSimController.toggleAds(true);
	}

	@Override
	public void update(float dTime) {
		super.update(dTime);
		ttl -= dTime;
		if(ttl < 0){
			mSimController.toggleAds(false);
			callback.run();
		}
	}
}
