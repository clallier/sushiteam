package game;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ArrayMap;

import engine.ContactListenerImpl;
import engine.InputController.InputType;
import engine.SimulationController;
import engine.input.KeyInputProcessor.Action;
import game.behavior.FollowCam;
import game.behavior.WaveController;
import game.entity.ControlConfigurator;
import game.entity.GUI;
import game.entity.Hero;
import game.entity.SimulationMap;
import game.gui.ControlGUI.InputData;
import game.gui.PlayerControlInfo;


public class SimulationControllerSushiTeam extends SimulationController {
	private WaveController waves;

	@Override
	public void init(String file) throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {
		Models.load();
		Constants.load();
		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		mSimulationRenderer.setViewport(Constants.worldw*10/2,Constants.screenh/2);


		//createControlScreen();

		createGameScreen(null);

	}

	public void createControlScreen() throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		// affichage infos
		createEntity(ControlConfigurator.class.getName(), 0, 0);
	}

	public void createGameScreen(Array<PlayerControlInfo> infos) throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		// mapfe
		createEntity(SimulationMap.class.getName(), 0, 0);

		if(infos == null){
			createPlayer(Hero.class.getName(), Constants.worldw/2, Constants.worldh/2,
					new InputData(0, InputType.Keyboard));

		}else{
			for (PlayerControlInfo info : infos) {
				InputData d = info.getData();
				if(d != null)
					createPlayer(Hero.class.getName(), Constants.worldw/2, Constants.worldh/2, d);
			}
		}
			//agetPlayers().get(0).createBehavior(FollowCam.class.getName());
			createEntity(GUI.class.getName(), 0, 0);
			waves = createEntity(WaveController.class.getName(), 0, 0);
			//	sendMessage(new SoundMessage(Sounds.theme, -1, true, false, Order.play));
		}

		@Override
		public void resize(int width, int height) {
			super.resize(width, height);
			//		Constants.screenh = height;
			//		Constants.screenw = width;
		}

		@Override
		public void dispose() {
			super.dispose();
			if(waves != null)
				waves.dispose();
		}



	}
