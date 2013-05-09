package game.behavior;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import game.behavior.tags.KO;
import game.entity.Hero;
import game.message.DammageMessage;
import game.message.SushiMessageType;

public class Dammageable extends Behavior {

	protected float mPVMax;
	protected float mPV;
	protected float mRegenFactor;

	public void setValues(float PVMax, float regenFactor) {
		mPVMax = mPV = PVMax;
		mRegenFactor = regenFactor;
	}

	public float getmPVMax() {
		return mPVMax;
	}

	public float getPV() {
		return mPV;
	}

	@Override
	public void update(float dTime) {
		if(mPV < mPVMax)
			mPV += dTime * mRegenFactor;
		if(mPV > mPVMax)
			mPV = mPVMax;
	}

	public boolean sendMessage(BaseMessage msg) {
		if(msg.destEntityID == mEntity.getId() && msg.messageType == SushiMessageType.Damage) {
			DammageMessage m = (DammageMessage)msg;
			if(m.mDamage > 0 && mPV > 0){
				hit(m.mDamage);
			}
			if(m.mDamage < 0){
				if(mPV <= 0){
					mSimController.toggleEntity(mEntity.getId(), true);
					mEntity.removeBehavior(KO.class);
				}
				hit(m.mDamage);
			}
			return true;
		}

		return false;
	}

	protected void hit (float hitPoints) {
		mPV -= hitPoints;
		if(mPV <= 0){
			mPV = 0;
			try {
				if(mEntity instanceof Hero)
					mEntity.createBehavior(KO.class.getName());
				else{
					mSimController.removeEntity(mEntity.getId());
				}
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
		}
		if(mPV > mPVMax)
			mPV = mPVMax;
	}

	protected void heal (float lifePoints) {
		if(mPV < mPVMax)
			mPV += lifePoints;
	}

	public float getRatio() {
	
		return mPV/mPVMax;
	}


}
