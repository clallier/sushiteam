package game.factory;

import engine.trigger.ConditionTrigger;
import engine.trigger.KrakenDeathCondition;
import game.constants.Constants.Condition;
import game.entity.WaveController;
import game.levels.GameLevel;
import game.trigger.CryoTubeCondition;
import game.trigger.NoredCondition;
import game.trigger.PlayerActiveCondition;
import game.trigger.WavesCondition;

public class WaveConditionFactory {

	public static ConditionTrigger create(Condition condition, GameLevel lvl, WaveController waves) {
		
		if(condition == Condition.NoredDeathCondition)
			return new NoredCondition(lvl, waves);
		
		else if (condition == Condition.DefaultWaveCondition)
			return new WavesCondition(lvl, waves);
		
		else if (condition == Condition.CryotubeCondition)
			return new CryoTubeCondition();
		
		else if (condition == Condition.PlayerActiveCondition)
			return new PlayerActiveCondition(waves);
		
		else if (condition == Condition.KrakenDeathCondition)
			return new KrakenDeathCondition();
		
		// default case
		else return new WavesCondition(lvl, waves);
	}

}
