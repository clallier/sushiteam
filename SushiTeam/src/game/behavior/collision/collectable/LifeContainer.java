package game.behavior.collision.collectable;

import engine.Entity;
import game.Constants;
import game.behavior.tags.HeroTAG;
import game.entity.Hero;
import game.message.DammageMessage;

public class LifeContainer extends Collectable{
	int heal = Constants.healbox;
	
	@Override
	public void interact(Entity from) {
		if(from.hasBehaviour(HeroTAG.class)){
			Hero h = (Hero) from;
			if(h.dammageable.getPV() < h.dammageable.getmPVMax()){
				mSimController.removeEntity(mEntity.getId());
				mSimController.sendMessage(new DammageMessage(h.getId(),-heal));
			}
		}
	}

	@Override
	protected void onCollisionBegin(int otherId) {
		interact(mSimController.getEntity(otherId));		
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub
		
	}

}
