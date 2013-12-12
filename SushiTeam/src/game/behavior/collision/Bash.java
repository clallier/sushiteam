package game.behavior.collision;

import engine.behavior.tools.Collision;
import engine.entity.Entity;
import engine.message.PlaySound;
import engine.message.ShowAnimation;
import game.behavior.tags.AllyTag;
import game.constants.Sounds;
import game.message.DammageMessage;
import game.message.ScoreMessage;

public class Bash extends Collision {
	float cd = 3000;
	float wait = 0;
	Entity mTarget = null;
	
	public Bash() {
		askSensor = false;
	}

	@Override
	protected void onCollisionBegin(int otherId) {
		if(wait <= 0) {
			sendDamages(otherId);
		}
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		if(mTarget != null && otherId == mTarget.getId())
			mTarget = null;
	}

	@Override
	public void update(float dTime) {
		if(wait <= 0) {
			wait = 0;
			sendDamages();
		}
		else 
			wait -= dTime;
	}
	
	protected void sendDamages(int otherId) {
		Entity other = mSimController.getEntity(otherId);
		if(other.hasBehaviour(AllyTag.class)) {
			mSimController.sendMessage(new ShowAnimation(mEntity.getId(), "bash", 1));
			mTarget = other;
			sendDamages();
		}
	}

	protected void sendDamages() {
		if(mTarget == null)
			return;
		
		mSimController.sendMessage(new ScoreMessage(1));
		mTarget.sendMessage(new DammageMessage(mTarget.getId(), 1,-1));
		mSimController.sendMessage(new PlaySound(Sounds.bashHit));
		wait = cd;
	}
}
