package game;

import com.badlogic.gdx.math.Vector2;

import engine.ContactListenerImpl;
import engine.InputController.InputType;
import engine.SimulationController;
import game.behavior.WaveController;
import game.entity.Hero;
import game.entity.Infos;
import game.entity.Wall;

public class SimulationControllerSushiTeam extends SimulationController {


	@Override
	public void init(String file) throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {

		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		int s = 4;
		int nbW = 800/(s*10);
		int nbH = 800/(s*10);
		for(int i = -1 ; i <nbW+1; ++i ){
			for(int j=nbH-1; j>=0; --j) {
				if((i==-1 || i == nbW || j==0 || j == nbH-1)) {
					Wall w = createEntity(Wall.class.getName(), i, j);
					w.getBody().setTransform(
							new Vector2(s/2f+i*s,s/2f+j*s),w.getBody().getAngle());
				}
			}
		}
		
		createEntity(Infos.class.getName(), 0, 0);

		createPlayer(Hero.class.getName(), 40, 40,InputType.Keyboard); //scaled
		createPlayer(Hero.class.getName(), 30, 40,InputType.Joy1);

//		createEntity(Boss.class.getName(), 10, 10);
		WaveController cont = createEntity(WaveController.class.getName(), 0, 0);

		//createEntity(Box.class.getName(), 20, 20);
		
		// affichage infos
		createEntity(Infos.class.getName(), 0, 0);
	}



}
