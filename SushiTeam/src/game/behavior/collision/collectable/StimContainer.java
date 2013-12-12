package game.behavior.collision.collectable;

import engine.entity.Entity;
import engine.entity.Notification;
import engine.message.PlaySound;
import game.behavior.stim.Stim;
import game.behavior.tags.HeroTAG;
import game.constants.Sounds;

public class StimContainer extends Collectable{
	Stim stim;
	private boolean interact;
	int id = -1;
	@Override
	public boolean interact(Entity from) {
		if(from != null && from.hasBehaviour(HeroTAG.class)){
			from.createBehavior(stim);
			mEntity.destroy();
			mSimController.sendMessage(new PlaySound(Sounds.take));
			mSimController.createEntity(new Notification(stim.getText(),2000),(int) mEntity.getBody().getPosition().x, (int)mEntity.getBody().getPosition().y);
			return true;
		}
		return false;
	}

	@Override
	protected void onCollisionBegin(int otherId) {
		interact = true;
		id = otherId;
	}

	@Override
	protected void onCollisionEnd(int otherId) {

	}

	@Override
	public void update(float dTime) {
		if(interact){
			interact(mSimController.getEntity(id));
			id = -1;
			interact = false;
		}
		
	}

	public void setStim(Stim stim) {
		this.stim = stim;
	}

}
