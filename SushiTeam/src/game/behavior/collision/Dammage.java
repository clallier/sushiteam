package game.behavior.collision;

import engine.SimulationController;
import engine.behavior.tools.Collision;
import engine.entity.Entity;
import engine.message.PlaySound;
import game.behavior.Dammageable;
import game.entity.BarricadeWall;
import game.entity.SushiHero;
import game.entity.mobs.Mob;
import game.constants.Constants;
import game.message.DammageMessage;

public class Dammage extends Collision{
	private float dammage;
	public String sound = "";
	boolean hasSound = false;
	boolean destroyedOnCollision = false;
	public boolean ennemy = false;
	public boolean friendlyFire = false;
	public int src = -1;
	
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
		System.out.println( " " + e);
		if(e.hasBehaviour(Dammageable.class) && friendlyFire || ((ennemy && e instanceof SushiHero || e instanceof BarricadeWall) || (!ennemy && e instanceof Mob))){
			if(hasSound)
				mSimController.sendMessage(new PlaySound(sound));
			e.getBody().setLinearVelocity(e.getBody().getLinearVelocity().scl(Constants.dammageSlowFactor));
			e.getBody().applyLinearImpulse(mEntity.getBody().getLinearVelocity().cpy().scl(Constants.dammageKick),e.getBody().getLocalCenter(), true);
			e.sendMessage(new DammageMessage(e.getId(),dammage,src));
			if(destroyedOnCollision)
				mEntity.destroy();
		}
	}

	@Override
	public void update(float dTime) {
	}

	@Override
	protected void onCollisionEnd(int otherId) {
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

	public float getDammage() {
		return dammage;
	}

}
