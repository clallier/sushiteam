package game;

import com.badlogic.gdx.utils.Array;

import engine.ContactListenerImpl;
import engine.SimulationController;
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
		//*
		createControlScreen();
		/*/
		createGameScreen(infos);
		//*/
	}

	public void createControlScreen() throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		// affichage infos
		createEntity(ControlConfigurator.class.getName(), 0, 0);
	}

	public void createGameScreen(Array<PlayerControlInfo> infos) throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		// map
		createEntity(SimulationMap.class.getName(), 0, 0);

		for (PlayerControlInfo info : infos) {
			InputData d = info.getData();
			if(d != null)
				createPlayer(Hero.class.getName(), 40, 40, d);
		}
		createEntity(GUI.class.getName(), 0, 0);
		//waves = createEntity(WaveController.class.getName(), 0, 0);

	//	sendMessage(new SoundMessage(Sounds.theme, -1, true, false, Order.play));
	}

	@Override
	public void dispose() {
		super.dispose();
		if(waves != null)
			waves.dispose();
	}



}
