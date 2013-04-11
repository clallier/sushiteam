package game.trigger;

import engine.Trigger;
import game.entity.Mob;

public class surpriseTrigger extends Trigger {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=0; i<1; ++i) {
			try {
				int y = (int)(Math.random()*800); 
				mSimController.createEntity(Mob.class.getName(), 100, y);
			} catch (InstantiationException e) {
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			

		}
	}

}
