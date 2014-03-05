package game.trigger;

import engine.entity.Entity;
import engine.trigger.ConditionTrigger;
import game.PlayerScore;
import game.entity.WaveController;
import game.scene.GlobalVariables;

public class PlayerActiveCondition extends ConditionTrigger {

	WaveController waveController;
	
	public PlayerActiveCondition(WaveController w) {
		super();
		this.waveController = w;
	}

	@Override
	public boolean isVerified() {
		for (Entity e : mSimController.getPlayers()) { 
			if(e.getBody().isActive()){
				return false;
			}
		}

		return true;
	}

	@Override
	public boolean exec() {
		PlayerScore score = new PlayerScore();
		score.lvl = waveController.getId();
		score.score = (int) waveController.gameScore;
		score.time = (int) waveController.time;
		score.maxComboTime = (int) waveController.timeAtMax;
		GlobalVariables.score = score;
		mSimController.switchScene("Score", true);
		return true; 
	}

}
