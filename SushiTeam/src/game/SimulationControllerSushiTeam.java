package game;

import com.badlogic.gdx.math.Vector2;

import engine.ContactListenerImpl;
import engine.SimulationController;
import game.entity.Hero;
import game.entity.Wall;
import game.trigger.surpriseTrigger;

public class SimulationControllerSushiTeam extends SimulationController {

	public enum Tags {Motion};

	@Override
	public void init(String file) throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {

		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		int nbW = 800/32;
		int nbH = 800/32;
		for(int i = 0 ; i <nbW; ++i ){
			for(int j=0; j<nbH; ++j) {
				if((i==0 || i == nbW-1 || j==0 || j == nbH-1)) {
					Wall w = createEntity(Wall.class.getName(), i, j);
					w.getBody().setTransform(new Vector2(1.6f+i*3.2f,1.6f+j*3.2f),w.getBody().getAngle());
				}
			}
		}


		createEntity(Hero.class.getName(), 40, 40); //scaled

		createTrigger(surpriseTrigger.class.getName(), 0, 1, 1);
	}

}
