package game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;

import engine.ContactListenerImpl;
import engine.InputController.InputType;
import engine.SimulationController;
import engine.message.SoundMessage;
import engine.message.SoundMessage.Order;
import game.behavior.WaveController;
import game.entity.ExtWall;
import game.entity.Hero;
import game.entity.Infos;
import game.entity.Wall;

public class SimulationControllerSushiTeam extends SimulationController {
	private WaveController waves;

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
		if(SushiGame.simulate){
			mSimPlayer.setVolume(0);
		}

		createEntity(Infos.class.getName(), 0, 0);

		createPlayer(Hero.class.getName(), 40, 40,InputType.Keyboard);
		//createPlayer(Hero.class.getName(), 30, 40,InputType.Numpad);

		//		createEntity(Boss.class.getName(), 10, 10);
		waves = createEntity(WaveController.class.getName(), 0, 0);

		//createEntity(Box.class.getName(), 20, 20);

		// affichage infos
		createEntity(Infos.class.getName(), 0, 0);
		ExtWall wall = createEntity(ExtWall.class.getName(), 0, 0);
		wall.getBody().setTransform(new Vector2(w/2,-2),wall.getBody().getAngle());
		wall.setSize(w/2, 2);

		wall = createEntity(ExtWall.class.getName(), 0, 0);
		wall.setSize(w/2, 2);
		wall.getBody().setTransform(new Vector2(w/2,h+2),wall.getBody().getAngle());

		wall = createEntity(ExtWall.class.getName(), 0, 0);
		wall.setSize(2, h/2);
		wall.getBody().setTransform(new Vector2(w+2,h/2),wall.getBody().getAngle());

		wall = createEntity(ExtWall.class.getName(), 0, 0);
		wall.setSize(2, h/2);
		wall.getBody().setTransform(new Vector2(-2,h/2),wall.getBody().getAngle());
		sendMessage(new SoundMessage("mainTheme.mp3",-1, true, false, Order.play));
	}

	@Override
	public void dispose() {
		super.dispose();
		waves.dispose();
	}

	

}
