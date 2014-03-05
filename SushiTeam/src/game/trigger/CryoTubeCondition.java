package game.trigger;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Predicate;

import engine.entity.CenteredNotification;
import engine.trigger.ConditionTrigger;
import game.constants.Strings;
import game.entity.Cryotube;

public class CryoTubeCondition extends ConditionTrigger {
	boolean messageShown = false;

	@Override
	public boolean isVerified() {
		@SuppressWarnings({ "rawtypes", "unchecked" })
		Array<Cryotube> array = mSimController.getEntities(new Predicate() {
			@Override
			public boolean evaluate(Object e) {
				if(e instanceof Cryotube) return true;
				else return false;
			}
			
		});
		
		int totalPV = 0;
		
		for(Cryotube n : array)
			totalPV += n.getDammage().getPV();
		
		if(totalPV > 0)
			return false;
		else return true;
	}

	@Override
	public boolean exec() {
		if(messageShown == false) {
			mSimController.registerEntity(new CenteredNotification(Strings.CryobubeDefeat), 0, 0);
			messageShown = true;
			return false;
		} else {
			// Goto score scene
			mSimController.switchScene("Score", true);
			return true;
		}

	}

}
