package game.trigger;

import engine.Trigger;
import engine.behavior.Box2DRenderer;
import engine.fsm.FSM;
import game.behavior.FSMBehaviour;
import game.behavior.MoveRandom;
import game.entity.Wall;
import game.state.Seeking;

public class surpriseTrigger extends Trigger {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=0; i<3; ++i) {
			Wall w;
			try {
				int y = (int)(Math.random()*80); 
				w = mSimController.createEntity(Wall.class.getName(), 10, y); //scaled
				w.setRenderer(Box2DRenderer.class.getName());
				w.createBehavior(MoveRandom.class.getName());
				
				FSMBehaviour fsmb = w.createBehavior(FSMBehaviour.class.getName());
				FSM fsm = fsmb.getFsm();
				Seeking s = fsm.createState(Seeking.class.getName());
				s.setEntity(w);
			} catch (InstantiationException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IllegalAccessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			

		}
	}

}
