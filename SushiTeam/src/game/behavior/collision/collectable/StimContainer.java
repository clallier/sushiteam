package game.behavior.collision.collectable;

import engine.Entity;
import game.behavior.stim.Stim;
import game.behavior.tags.HeroTAG;

public class StimContainer extends Collectable{
	Stim stim;
	@Override
	public void interact(Entity from) {
		if(from.hasBehaviour(HeroTAG.class)){
			from.createBehavior(stim);
			mSimController.removeEntity(mEntity.getId());
		}
	}

	@Override
	protected void onCollisionBegin(int otherId) {
		interact(mSimController.getEntity(otherId));

	}

	@Override
	protected void onCollisionEnd(int otherId) {
		
	}

	@Override
	public void update(float dTime) {
		
	}

	public void setStim(Stim stim) {
		this.stim = stim;
	}

}
