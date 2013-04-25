package game.behavior;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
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

	public float getmPV() {
		return mPV;
	}
	
	@Override
	public void update(float dTime) {
		if(mPV < mPVMax)
			mPV += dTime * mRegenFactor;
	}
	
	public boolean sendMessage(BaseMessage msg) {
		if(msg.destEntityID == mEntity.getId() && msg.messageType == SushiMessageType.Damage) {
			DammageMessage m = (DammageMessage)msg;
			hit(m.mDamage);
			return true;
		}
		
		// TODO heal
		/*
		if(msg.destEntityID == mEntity.getId() && msg.messageType == SushiMessageType.Heal) {
			HealMessage m = (HealMessage)msg;
			heal(m.mHeal);
			return true;
		}
		*/
		return false;
	}

	protected void hit (float hitPoints) {
		mPV -= hitPoints;
		System.out.println("hp " + hitPoints + " " + mPV);
		// TODO nice transition
		if(mPV <= 0)
			mEntity.destroy();
	}
	
	protected void heal (float lifePoints) {
		if(mPV < mPVMax)
			mPV += lifePoints;
	}
	
	
}
