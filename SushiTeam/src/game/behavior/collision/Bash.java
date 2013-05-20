package game.behavior.collision;

import engine.Entity;
import engine.message.SoundMessage;
import game.Sounds;
import game.behavior.tags.HeroTAG;
import game.message.DammageMessage;
import game.message.ScoreMessage;

public class Bash extends Collision {
	float cd = 3000;
	float wait = 0;
	
	public Bash() {
		askSensor = false;
	}

	@Override
	protected void onCollisionBegin(int otherId) {
		if(wait <= 0) {
			Entity other = mSimController.getEntity(otherId);
			if(other.hasBehaviour(HeroTAG.class)) {
				mSimController.
				sendMessage(new ScoreMessage(1));
				other.sendMessage(new DammageMessage(otherId, 1));
				mSimController.sendMessage(new SoundMessage(Sounds.bashHit));
				wait = cd;
			}
		}
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		// TODO Auto-generated method stub

	}

	@Override
	public void update(float dTime) {
		if(wait <= 0)
			wait = 0;
		else 
			wait -= dTime;
	}

}
