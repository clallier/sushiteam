package game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import engine.ContactListenerImpl;
import engine.SimulationController;
import engine.message.SoundMessage;
import game.behavior.WaveController;
import game.entity.ControlGUI;
import game.entity.ControlGUI.InputData;
import game.entity.ExtWall;
import game.entity.Hero;
import game.entity.HeroesGUI;
import game.entity.Wall;
import game.gui.PlayerControlInfo;

public class SimulationControllerSushiTeam extends SimulationController {
	private WaveController waves;

	@Override
	public void init(String file) throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {

		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		createControlScreen();
	}

	public void createControlScreen() throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		createEntity(ControlGUI.class.getName(), 0, 0);
	}

	public void createGameScreen(Array<PlayerControlInfo> infos) throws InstantiationException, IllegalAccessException, ClassNotFoundException{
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
			sendMessage(new SoundMessage(0));
		}
		for (PlayerControlInfo inf : infos) {
			InputData d = inf.getData();
			System.out.println("add player " + d.playerId); //TODO ID PLAYER!
			if(d != null)
				createPlayer(Hero.class.getName(), 40, 40,d);
		}

		waves = createEntity(WaveController.class.getName(), 0, 0);

		// affichage infos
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

		createEntity(HeroesGUI.class.getName(), 0, 0);
		//sendMessage(new SoundMessage("mainTheme.mp3",-1, true, false, Order.play));

	}

	@Override
	public void dispose() {
		super.dispose();
		if(waves != null)
			waves.dispose();
	}



}
