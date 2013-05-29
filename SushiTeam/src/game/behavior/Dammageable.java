package game.behavior;

import com.badlogic.gdx.graphics.Color;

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
	protected float mHitTimerMax = 100, mHitTimer=0; 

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
		
		if(mHitTimer > 0)
			mHitTimer -= dTime;
		
		if(mHitTimer < 0) {
			mHitTimer = 0;
			mEntity.getRenderer().setColor(Color.WHITE);
			//System.out.println(mEntity.toString() + " WHITE");
		}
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
		mEntity.getRenderer().setColor(Color.ORANGE);
		mHitTimer = mHitTimerMax;
		//System.out.println(mEntity.toString() + " RED");
		
		if(mPV <= 0){
			mPV = 0;
			if(mEntity instanceof Hero)
				mEntity.createBehavior(new KO());
			else{
				mEntity.destroy();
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
