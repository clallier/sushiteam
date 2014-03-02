package game.factory;

import engine.trigger.ConditionTrigger;
import game.constants.Constants.Condition;
import game.entity.WaveController;
import game.levels.GameLevel;
import game.trigger.NoredCondition;
import game.trigger.WavesCondition;

public class WaveConditionFactory {

	public static ConditionTrigger create(GameLevel lvl, WaveController waves) {
		
		if(lvl.getVictoryCondition() == Condition.NoredDeathCondition)
			return new NoredCondition(lvl, waves);
		
		else if (lvl.getVictoryCondition() == Condition.DefaultWaveCondition)
			return new WavesCondition(lvl, waves);
		
		// default case
		else return new WavesCondition(lvl, waves);
	}

}
