package game.behavior;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;

import engine.behavior.Behavior;
import engine.message.BaseMessage;
import game.entity.SushiHero;
import game.message.DammageMessage;
import game.message.KillCount;
import game.message.SushiMessageType;

public class Dammageable extends Behavior {
	protected float mPVMax;
	protected float mPV;
	protected float mRegenFactor;
	protected float mHitTimerMax = 100, mHitTimer=0; 
	Color color = new Color(0xffffffff);
	protected boolean hit = false;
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
		Color c = Color.WHITE;
		if(hit)
			mHitTimer -= dTime;
		
		if(hit && mHitTimer < 0) {
			hit = false;
			mEntity.getRenderer().setColor(color);
		}
	}

	public boolean handleMessage(BaseMessage msg) {
		if(msg.destEntityID == mEntity.getId() && msg.messageType == SushiMessageType.Damage) {
			DammageMessage m = (DammageMessage)msg;
			if(m.mDamage > 0 && mPV > 0){
				hit(m.mDamage,m.src);
			}
			if(m.mDamage < 0){
				if(mPV <= 0){
					mSimController.toggleEntity(mEntity.getId(), true);
				}
				hit(m.mDamage,m.src);
			}
			return true;
		}

		return false;
	}

	public void hit (float hitPoints, int src) {
		mPV -= hitPoints;
		mEntity.getRenderer().setColor(Color.RED);
		mHitTimer = 100;
		Gdx.input.vibrate(50);
		hit = true;
		mHitTimer = mHitTimerMax;
		
		if(mPV <= 0){
			mPV = 0;
			if(src > 0){
				mSimController.sendMessage(new KillCount(src, 1));
			}
			if(mEntity instanceof SushiHero) {
				mSimController.toggleEntity(mEntity.getId(), false);
			} else {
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
