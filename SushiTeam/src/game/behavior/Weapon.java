package game.behavior;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.MessageType;
import game.message.EmptyMessage;
import game.message.SushiMessageType;

public abstract class Weapon extends Behavior{
	
	private boolean continuousFire = true;
	private float reloadTime;



	private float reloadTimer;
	private boolean toggled;
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == MessageType.Fire){
			FireToggled();
			return true;
		}
		return false;
	}
	

	
	protected void FireToggled(){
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
	
	public float getReloadTimer() {
		return reloadTimer;
	}



	public void setReloadTimer(float reloadTimer) {
		this.reloadTimer = reloadTimer;
	}



	@Override
	public void update(float dTime) {
		if(toggled)
			onUpdateWhileToggled(dTime);
		reloadTime += dTime;
	}
	

	
	protected void reload(){
		reloadTime = 0;
	}

	protected void onToggledOn(){
		if(isReloaded()){
			fire();
			reload();
		}
	}
	
	protected void onToggledOff(){
		
	}
	
	public void	onUpdateWhileToggled(float dt){
		if(continuousFire && isReloaded()){
			fire();
			reload();
		}
	}
	
	protected abstract boolean fire();
	
	protected boolean isReloaded() {
		return reloadTime >= reloadTimer;
	}

	public void setContinuousFire(boolean continuousFire) {
		this.continuousFire = continuousFire;
	}
	
}
