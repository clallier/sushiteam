package game.behavior;

import engine.SimulationController;
import engine.entity.Entity;
import game.behavior.collision.FOV;
import game.constants.Constants;
import game.message.SpeedStimMsg;

public class HasteAura extends FOV{
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		ennemy = true;
		askSensor = false;
		mSimController.sendMessage(new SpeedStimMsg(mEntity.getId(), Constants.HasteAuraSpeed));
	}

	@Override
	protected void onCollisionEnd(int otherId) {
		super.onCollisionEnd(otherId);
		if(!allied.contains(otherId,false))
			mSimController.sendMessage(new SpeedStimMsg(otherId, 1));
	}
	
	@Override
	public void update(float dTime) {
		for (int  id : allied) {
			mSimController.sendMessage(new SpeedStimMsg(id, Constants.HasteAuraSpeed));
		}

		
	}
	
	@Override
	public void dispose() {
		super.dispose();
		for (int  id : allied) {
			mSimController.sendMessage(new SpeedStimMsg(id, 1));
		}
	}


}
