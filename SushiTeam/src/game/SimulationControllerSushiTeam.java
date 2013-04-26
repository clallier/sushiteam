package game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;

import engine.ContactListenerImpl;
import engine.InputController.InputType;
import engine.SimulationController;
import game.behavior.WaveController;
import game.entity.Hero;
import game.entity.InvisibleWall;
import game.entity.Wall;

public class SimulationControllerSushiTeam extends SimulationController {


	@Override
	public void init(String file) throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {

		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		int s = 4;
		float w = Gdx.graphics.getWidth()/10;
		float h = Gdx.graphics.getHeight()/10;
		int nbW = (int) (w/s);
		for(int i = -1 ; i <nbW+1; ++i ){
				Wall wall = createEntity(Wall.class.getName(), i, 0);
				wall.getBody().setTransform(new Vector2(s/2f+i*s,2),wall.getBody().getAngle());
				wall = createEntity(Wall.class.getName(), i, 80);
				wall.getBody().setTransform(new Vector2(s/2f+i*s,78),wall.getBody().getAngle());
		}
		
		InvisibleWall wall = createEntity(InvisibleWall.class.getName(), 0, 0);
		wall.getBody().setTransform(new Vector2(w/2,-2),wall.getBody().getAngle());
		wall.setSize(w/2, 2);
		
		wall = createEntity(InvisibleWall.class.getName(), 0, 0);
		wall.setSize(w/2, 2);
		wall.getBody().setTransform(new Vector2(w/2,h+2),wall.getBody().getAngle());
		
		wall = createEntity(InvisibleWall.class.getName(), 0, 0);
		wall.setSize(2, h/2);
		wall.getBody().setTransform(new Vector2(w+2,h/2),wall.getBody().getAngle());
		
		wall = createEntity(InvisibleWall.class.getName(), 0, 0);
		wall.setSize(2, h/2);
		wall.getBody().setTransform(new Vector2(-2,h/2),wall.getBody().getAngle());


		createPlayer(Hero.class.getName(),(int) (w/2-w/4), (int)h/2,InputType.Keyboard); //scaled
		createPlayer(Hero.class.getName(), (int)(w/2+w/4),(int) h/2,InputType.Joy1);

		WaveController cont = createEntity(WaveController.class.getName(), 0, 0);

	}



}
