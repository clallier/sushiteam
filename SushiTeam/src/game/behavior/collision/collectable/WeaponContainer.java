package game.behavior.collision.collectable;

import engine.InputController.InputType;
import engine.KeyNames;
import engine.entity.BouncingNotification;
import engine.entity.Entity;
import engine.entity.Notification;
import engine.input.KeyInputProcessor.Action;
import engine.message.PlaySound;
import game.behavior.consumable.Consumable;
import game.behavior.weapon.Weapon;
import game.constants.Sounds;
import game.entity.SushiHero;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

public class WeaponContainer extends Collectable{
	Weapon weapon;
	boolean primary = true;
	Notification pressNotif;
	@Override
	public boolean interact(Entity from) {
		SushiHero h = (SushiHero) from; 
		if(primary){
			Weapon w = h.weapons.get(weapon.getName());
			if(w == null)
				h.addWeapon(weapon);
			else
				if(w.getAmmo().isFull()){
					mSimController.registerEntity(new BouncingNotification("Full",2000),mEntity.getRelativePosition());
				}else{
					w.getAmmo().addCharger(w.getAmmo().getCapacity()/4);
				}
		}
		else
			h.addObject((Consumable) weapon);
		mSimController.sendMessage(new PlaySound(Sounds.take));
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

	Array<SushiHero> heroes = new Array<SushiHero>();
	private InputType bind;

	@Override
	protected void onCollisionBegin(int otherId) {
		Entity e = mSimController.getEntity(otherId);
		if(e instanceof SushiHero) {
			SushiHero h = (SushiHero)e;
			heroes.add(h);
			interact(h);
			interact(h);
		}
	}


	@Override
	protected void onCollisionEnd(int otherId) {
		Entity e = mSimController.getEntity(otherId);
		if(e instanceof SushiHero){
			heroes.removeValue((SushiHero) e, true);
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
		SushiHero h = heroes.get(0);
		bind = mSimController.getInputs().getInputType(h.getId());
		if(pressNotif == null){
			pressNotif = (Notification) mSimController.registerEntity(new BouncingNotification("X to switch"),
					(int) h.getRelativePosition().x,(int) (h.getRelativePosition().y+h.getSize().y*2));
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
