package game.conditions;

import game.behavior.SpawnPoint;
import game.conditions.WaveCondition;
import game.entity.WaveController;
import game.levels.GameLevel;

public class CleanWavesCondition extends WaveCondition{

	@Override
	public Boolean isVerified(GameLevel lvl, WaveController waveController) {
		if(lvl.getWaveCount() <= waveController.getWaveId()) {
			for(SpawnPoint p : waveController.getSpawnpoints()) {
				if(p.isOver() == false) {
					return false;
				}
			}
			return true;
		}
		return false;
	}
}
