package game.behavior.collision.collectable;

import engine.Entity;
import engine.InputController.InputType;
import engine.KeyNames;
import engine.input.KeyInputProcessor.Action;
import engine.message.SoundMessage;
import game.Sounds;
import game.behavior.tags.HeroTAG;
import game.behavior.weapon.Weapon;
import game.entity.Hero;
import game.gui.BouncingNotification;
import game.gui.Notification;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

public class WeaponContainer extends Collectable{
	Weapon weapon;
	boolean primary = true;
	Notification pressNotif;
	@Override
	public boolean interact(Entity from) {
		Hero h = (Hero) from; 
		Weapon w = (Weapon) h.createBehavior(weapon);
		if(primary){
			if(h.getPrimary() != null && weapon.getClass() == h.getPrimary().getClass() ){ //Add a charger if the hero already has this weapon
				h.getPrimary().getAmmo().addCharger();
				mEntity.destroy();
				removePressNotif();
				heroes.clear();
				return true;
			}
			h.setPrimaryWeapon(w);
		}
		else
			h.setSecondaryWeapon(w);
		mSimController.sendMessage(new SoundMessage(Sounds.take));
		mEntity.destroy();
		removePressNotif();
		heroes.clear();
		return true;
		
	}

	public Weapon getWeapon() {
		return weapon;
	}

	public void setWeapon(Weapon weapon) {
		this.weapon = weapon;
	}

	public boolean isPrimary() {
		return primary;
	}

	public void setPrimary(boolean primary) {
		this.primary = primary;
	}
	
	Array<Hero> heroes = new Array<Hero>();
	private InputType bind;
	
	@Override
	protected void onCollisionBegin(int otherId) {
		Entity e = mSimController.getEntity(otherId);
		if(e.hasBehaviour(HeroTAG.class)){
			Hero h = (Hero)e;
			heroes.add(h);
			if(isPrimary() && h.getPrimary() == null){
				interact(h);
			}
			if(!isPrimary() && h.getSecondary() == null){
				interact(h);
			}
		}
	}


	@Override
	protected void onCollisionEnd(int otherId) {
		Entity e = mSimController.getEntity(otherId);
		if(e.hasBehaviour(HeroTAG.class)){
			heroes.removeValue((Hero) e, true);
		}
	}


	@Override
	public void update(float dTime) {
		if(heroes.size >0){
			addPressNotif();
		}else{
			removePressNotif();
		}
	}
	
	protected void addPressNotif() {
		Hero h = heroes.get(0);
		bind = mSimController.getInputs().getInputType(h.getId());
		if(pressNotif == null){
			pressNotif = (Notification) mSimController.createEntity(new BouncingNotification("X to switch"),
					(int) h.getBody().getPosition().x,(int) (h.getBody().getPosition().y+h.getSize().y*2));
		}
		if(bind == null)
			return;
		ObjectMap<Action, Integer> binds = mSimController.getInputs().inputs.get(bind).getBind();
		if(binds == null)
			binds = mSimController.getInputs().joysticks.get(bind).getBind();
		int key = binds.get(Action.Fire);
		if(isPrimary())
			pressNotif.setText(KeyNames.getName(bind, key)+ "\nswitch weapon");
		else
			pressNotif.setText(KeyNames.getName(bind, key)+ "\nswitch consumable");
	}

	private void removePressNotif() {
		if(pressNotif != null){
			pressNotif.destroy();
			pressNotif = null;
		}
	}

}
