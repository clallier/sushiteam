package game.trigger;

import game.entity.WaveController;
import game.entity.mobs.NoredCore;
import game.levels.GameLevel;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Predicate;

public class NoredCondition extends WavesCondition {

	
	public NoredCondition(GameLevel lvl, WaveController w) {
		super(lvl, w);
	}

	@Override
	public boolean isVerified() {
		
		@SuppressWarnings({ "rawtypes", "unchecked" })
		Array<NoredCore> array = mSimController.getEntities(new Predicate() {
			@Override
			public boolean evaluate(Object e) {
				if(e instanceof NoredCore) return true;
				else return false;
			}
			
		});
		
		int totalPV = 0;
		
		for(NoredCore n : array)
			totalPV += n.getDammage().getPV();
		
		if(totalPV > 0)
			return false;
		else return true;
	}
}
