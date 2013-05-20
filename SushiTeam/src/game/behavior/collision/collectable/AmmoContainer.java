package game.behavior.collision.collectable;

import engine.Entity;
import engine.message.SoundMessage;
import game.Ammo;
import game.Sounds;
import game.behavior.tags.HeroTAG;
import game.entity.Hero;

public class AmmoContainer extends Collectable{

	Ammo.AmmoType type;

	public void setAmmo(Ammo.AmmoType type){
		this.type = type;
	}
	
	public Ammo.AmmoType getAmmoType(){
		return this.type;
	}

	@Override
	public void interact(Entity from) {
		if(from.hasBehaviour(HeroTAG.class)){
			Hero h = (Hero) from;
			if(h.getPrimary() != null){
				Ammo a = h.getPrimary().getAmmo();
				if(type == a.getType()){
					a.addCharger();
					mSimController.removeEntity(mEntity.getId());
					mSimController.sendMessage(new SoundMessage(Sounds.take));
				}
			}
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

}
