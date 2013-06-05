package game.behavior.collision.collectable;

import engine.Entity;
import game.Constants;
import game.behavior.tags.HeroTAG;
import game.entity.Hero;
import game.gui.BouncingNotification;
import game.gui.Notification;
import game.message.DammageMessage;

public class LifeContainer extends Collectable{
	int heal = Constants.healbox;
	private boolean interact;
	private int id = -1;
	private Entity fullnotif;
	@Override
	public boolean interact(Entity from) {
		if(from != null && from.hasBehaviour(HeroTAG.class)){
			Hero h = (Hero) from;
			if(h.dammageable.getPV() < h.dammageable.getmPVMax()){
				mEntity.destroy();
				mSimController.sendMessage(new DammageMessage(h.getId(),-heal));
				mSimController.createEntity(new Notification("+1 HP",2000),(int) mEntity.getBody().getPosition().x, (int)mEntity.getBody().getPosition().y);
				return true;
			}else{
				if(fullnotif == null || fullnotif.isDead())
					fullnotif = mSimController.createEntity(new BouncingNotification("HP full",2000),(int) mEntity.getBody().getPosition().x, (int)mEntity.getBody().getPosition().y);
				return false;
			}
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
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(float dTime) {
		if(interact){
			interact(mSimController.getEntity(id));
			interact = false;
			id = -1;
		}
	}

}
