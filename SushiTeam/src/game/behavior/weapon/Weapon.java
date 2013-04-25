package game.behavior.weapon;

import engine.Entity;
import engine.SimulationController;
import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.InputMessage;
import engine.message.MessageType;
import game.Ammo;
import game.message.EmptyMessage;
import game.message.SushiMessageType;

public abstract class Weapon extends Behavior{

	private boolean continuousFire = true;
	private float fireTimer;
	private float fireTime;
	private boolean toggled;
	private Ammo ammo;
	private boolean useAmmo = true;
	private boolean primary = true;


	public boolean isPrimary() {
		return primary;
	}

	public void setPrimary(boolean primary) {
		this.primary = primary;
	}

	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		fireTimer = 1000/getShotPerSec();
		ammo = initAmmo();
	}

	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == MessageType.Input){
			InputMessage m = (InputMessage) msg;
			if(m.mAAction == true && isPrimary()) //Toggled primary or secondary weapon?
				FireToggled();
			if(m.mBAction == true && !isPrimary()){ //Toggled primary or secondary weapon?
				FireToggled();
				FireToggled();
			}
			return true;
		}
		return false;
	}



	public void FireToggled(){
		toggled = !toggled;
		if(toggled){
			onToggledOn();
			mSimController.sendMessage(new EmptyMessage(mEntity.getId(),SushiMessageType.LockRotation));
		}
		else{
			onToggledOff();
			mSimController.sendMessage(new EmptyMessage(mEntity.getId(),SushiMessageType.LockRotation));
		}

	}

	public float getfireTimer() {
		return fireTimer;
	}


	@Override
	public void update(float dTime) {
		if(toggled)
			onUpdateWhileToggled(dTime);
		fireTime += dTime;
	}



	protected void cooldown(){
		fireTime = 0;
	}

	protected void onToggledOn(){
		if(isReloaded() && canFire()){
			fire();
			consumeAmmo(getAmmoConsumed(0));
			cooldown();
		}
	}

	protected void onToggledOff(){

	}

	public void	onUpdateWhileToggled(float dt){
		if(continuousFire && canFire()){
			fire();
			consumeAmmo(getAmmoConsumed(dt));
			cooldown();
		}
	}

	public void consumeAmmo(int nb){
		if(useAmmo)
			ammo.rmAmmo(nb);
	}

	protected abstract float getShotPerSec();

	protected abstract Ammo initAmmo();

	protected abstract int getAmmoConsumed(float dt);

	protected abstract boolean fire();

	public boolean isReloaded() {
		return fireTime >= fireTimer;
	}

	public boolean canFire() {
		return isReloaded() &&(!usesAmmo() || ammo.getAmmo() > 0);
	}

	public Ammo getAmmo() {
		return ammo;
	}

	public void setContinuousFire(boolean continuousFire) {
		this.continuousFire = continuousFire;
	}

	public boolean usesAmmo() {
		return useAmmo;
	}

	public void setUseAmmo(boolean useAmmo) {
		this.useAmmo = useAmmo;
	}

}
