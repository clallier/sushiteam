package game.trigger;

import engine.Trigger;
import game.entity.Mob;

public class surpriseTrigger extends Trigger {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=0; i<10; ++i) {
			try {
				int x = (int)(Math.random()*60)+10; 
				int y = (int)(Math.random()*60)+10; 
				mSimController.createEntity(Mob.class.getName(), x, y);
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
