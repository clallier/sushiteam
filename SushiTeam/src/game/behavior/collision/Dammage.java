package game.behavior.collision;

import engine.Entity;
import engine.SimulationController;
import engine.message.SoundMessage;
import game.behavior.Dammageable;
import game.message.DammageMessage;

public class Dammage extends Collision{
	private float dammage;
	public String sound = "";
	boolean hasSound = false;
	boolean destroyedOnCollision = false;
	
	public void setDestroyedOnCollision(boolean destroyedOnCollision) {
		this.destroyedOnCollision = destroyedOnCollision;
	}
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		askSensor = true;
	}
	
	@Override
	protected void onCollisionBegin(int otherId) {
		Entity e = mSimController.getEntity(otherId);
		if(hasSound)
			mSimController.sendMessage( new SoundMessage(sound));
		e.sendMessage(new DammageMessage(e.getId(),dammage));
		if(destroyedOnCollision && e.hasBehaviour(Dammageable.class))
			mSimController.removeEntity(mEntity.getId());
	}

	@Override
	public void update(float dTime) {
		// TODO Auto-generated method stub
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		// TODO Auto-generated method stub
	}

	public void setSound(String sound) {
		this.sound = sound;
		if(sound != null)
			hasSound = true;
		else
			hasSound = false;
	}
	
	public void setDammage(float dammage) {
		this.dammage = dammage;
	}

}
