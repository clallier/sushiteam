package game;

import engine.ContactListenerImpl;
import engine.InputController.InputType;
import engine.SimulationController;
import engine.message.SoundMessage;
import engine.message.SoundMessage.Order;
import game.behavior.WaveController;
import game.entity.Hero;
import game.entity.ControlConfigurator;
import game.entity.SimulationMap;
import game.gui.ControlGUI;


public class SimulationControllerSushiTeam extends SimulationController {
	private WaveController waves;

	@Override
	public void init(String file) throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {

		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		//*
		createControlScreen();
		/*/
		createGameScreen();
		//*/
	}

	public void createControlScreen() throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		// affichage infos
		createEntity(ControlConfigurator.class.getName(), 0, 0);
	}
	
	public void createGameScreen() throws InstantiationException, IllegalAccessException, ClassNotFoundException{
		// map
		createEntity(SimulationMap.class.getName(), 0, 0);

		createPlayer(Hero.class.getName(), 40, 40,InputType.Keyboard);
		createPlayer(Hero.class.getName(), 20, 40,InputType.Numpad);

		waves = createEntity(WaveController.class.getName(), 0, 0);

		if(!SushiGame.simulate)
			sendMessage(new SoundMessage(Sounds.theme, -1, true, false, Order.play));
	}

	@Override
	public void dispose() {
		super.dispose();
		if(waves != null)
			waves.dispose();
	}



}
