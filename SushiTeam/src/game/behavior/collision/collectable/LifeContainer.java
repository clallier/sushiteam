package game.behavior.collision.collectable;

import engine.entity.BouncingNotification;
import engine.entity.Entity;
import engine.entity.Notification;
import game.behavior.tags.HeroTAG;
import game.constants.Constants;
import game.entity.SushiHero;
import game.message.DammageMessage;

public class LifeContainer extends Collectable{
	int heal = Constants.healbox;
	private boolean interact;
	private int id = -1;
	private Entity fullnotif;
	
	public LifeContainer(){
		super();
	}
	
	public LifeContainer(int l){
		super();
		heal = l;
	}
	
	@Override
	public boolean interact(Entity from) {
		if(from != null && from.hasBehaviour(HeroTAG.class)){
			SushiHero h = (SushiHero) from;
			if(h.dammageable.getPV() < h.dammageable.getmPVMax()){
				mEntity.destroy();
				mSimController.sendMessage(new DammageMessage(h.getId(),-heal,-1));
				mSimController.createEntity(new Notification("+" + heal+"HP",2000),(int) mEntity.getBody().getPosition().x, (int)mEntity.getBody().getPosition().y);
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
