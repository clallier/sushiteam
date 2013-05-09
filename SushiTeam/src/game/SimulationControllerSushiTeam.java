package game;

import engine.ContactListenerImpl;
import engine.InputController.InputType;
import engine.SimulationController;
import engine.message.SoundMessage;
import engine.message.SoundMessage.Order;
import game.behavior.WaveController;
import game.entity.ControlGUI;
import game.entity.Hero;
import game.entity.HeroesGUI;
import game.entity.Infos;
import game.entity.SimulationMap;


public class SimulationControllerSushiTeam extends SimulationController {
	private WaveController waves;

	@Override
	public void init(String file) throws InstantiationException,
	IllegalAccessException, ClassNotFoundException {

		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		// map
		createEntity(SimulationMap.class.getName(), 0, 0);

		createPlayer(Hero.class.getName(), 40, 40,InputType.Keyboard);
		createPlayer(Hero.class.getName(), 20, 40,InputType.Numpad);

		waves = createEntity(WaveController.class.getName(), 0, 0);

		// affichage infos
		createEntity(Infos.class.getName(), 0, 0);

		createEntity(HeroesGUI.class.getName(), 0, 0);
		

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
