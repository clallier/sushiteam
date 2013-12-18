package game.behavior;

import game.constants.Constants.DropType;
import game.entity.WaveController;
import game.factory.DropFactory;


public class MobDropOnDeath extends DropOnDeath {

	public DropType type;
	public WaveController w;

	public MobDropOnDeath(WaveController wave, DropType d){
		this.type = d;
		this.w = wave;
	}

	@Override
	protected void drop() {
		DropFactory.createDrop(mSimController, type, pos.x, pos.y);
	}

}
