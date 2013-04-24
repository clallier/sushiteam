package game;

import com.badlogic.gdx.math.Vector2;

import engine.ContactListenerImpl;
import engine.SimulationController;
import game.entity.Hero;
import game.entity.Mob;
import game.entity.Wall;
import game.entity.boxes.Box;
import game.trigger.surpriseTrigger2;

public class SimulationControllerSushiTeam extends SimulationController {


	@Override
	public void init(String file) throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {

		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		int nbW = 800/48;//48
		int nbH = 800/48;//48
		for(int i = 0 ; i <nbW; ++i ){
			for(int j=nbH-1; j>=0; --j) {
				if((i==0 || i == nbW-1 || j==0 || j == nbH-1)) {
					Wall w = createEntity(Wall.class.getName(), i, j);
					w.getBody().setTransform(
							new Vector2(
									2.4f+i*4.8f,
									2.4f+j*4.8f),
									w.getBody().getAngle());
				}
			}
		}


		Hero player = createEntity(Hero.class.getName(), 40, 40); //scaled
		setPlayer(player);
		
		createEntity(Mob.class.getName(), 30, 30);
		
//		createEntity(Boss.class.getName(), 10, 10);
		//createTrigger(surpriseTrigger.class.getName(), 0, 1, 1);
		//createTrigger(surpriseTrigger2.class.getName(), 0, 1, -2);
		//createEntity(Turret.class.getName(), 50, 30);
		//createEntity(Box.class.getName(), 20, 20);

	}



}
