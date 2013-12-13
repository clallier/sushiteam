package game.behavior.collision.collectable;

import engine.entity.BouncingNotification;
import engine.entity.Entity;
import engine.entity.Notification;
import engine.message.PlaySound;
import game.Ammo;
import game.behavior.tags.HeroTAG;
import game.constants.Sounds;
import game.entity.SushiHero;

public class AmmoContainer extends Collectable{

	Ammo.AmmoType type;
	private boolean interact;
	private int id;

	public void setAmmo(Ammo.AmmoType type){
		this.type = type;
	}
	
	public Ammo.AmmoType getAmmoType(){
		return this.type;
	}

	@Override
	public boolean interact(Entity from) {
		if(from != null && from.hasBehaviour(HeroTAG.class)){
			SushiHero h = (SushiHero) from;
			if(h.getPrimary() != null){
				Ammo a = h.getPrimary().getAmmo();
				if(type == a.getType()){
					if(!a.isFull()){
						a.addCharger();
						mEntity.destroy();
						mSimController.sendMessage(new PlaySound(Sounds.take));
						mSimController.createEntity(new Notification("+1 Loader",2000),(int) mEntity.getBody().getPosition().x, (int)mEntity.getBody().getPosition().y);
						return true;
					}else{
						mSimController.createEntity(new BouncingNotification("Full",2000),(int) mEntity.getBody().getPosition().x, (int)mEntity.getBody().getPosition().y);
						return false;
					}
				}else{
					mSimController.createEntity(new BouncingNotification("Wrong ammo",2000),(int) mEntity.getBody().getPosition().x, (int)mEntity.getBody().getPosition().y);
					return false;
				}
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

	}

	@Override
	public void update(float dTime) {
		if(interact){
			interact(mSimController.getEntity(id));
			id = -1;
			interact = false;
		}
	}

}
