package game.behavior;

import engine.Entity;
import engine.behavior.Behavior;
import engine.message.BaseMessage;
import engine.message.MessageType;

public abstract class Weapon extends Behavior{
	
	private boolean continuousFire = true;
	private float reloadTime;
	private float reloadTimer;
	private boolean toggled;
	protected Entity source;
	
	@Override
	public boolean sendMessage(BaseMessage msg) {
		if(msg.messageType == MessageType.Fire){
			FireToggled();
			return true;
		}
		return false;
	}
	
	public float getReloadTimer() {
		return reloadTimer;
	}
	public void setReloadTimer(float reloadTimer) {
		this.reloadTimer = reloadTimer;
	}
	
	protected void FireToggled(){
		toggled = !toggled;
		if(toggled)
			onToggledOn();
		else
			onToggledOff();
	}
	
	@Override
	public void update(float dTime) {
		if(toggled)
			onUpdateWhileToggled(dTime);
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
		if(continuousFire && isReloaded())
			fire();
	}
	
	protected abstract boolean fire();
	
	protected boolean isReloaded() {
		return reloadTime >= reloadTimer;
	}

	public Entity getSource() {
		return source;
	}

	public void setSource(Entity source) {
		this.source = source;
	}
	
}
