package game;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Array;

import engine.ContactListenerImpl;
import engine.Entity;
import engine.InputController.InputType;
import engine.SimulationController;
import engine.message.SoundMessage;
import engine.message.SoundMessage.Order;
import game.behavior.ButtonsGUI;
import game.behavior.FollowCam;
import game.behavior.TouchpadGUI;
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
	public void init(String file) {
		Constants.load();
		Anims.load(mSimulationRenderer.mAssets);
		Models.load(mSimulationRenderer.mAssets);
		
		ContactListenerImpl l = new ContactListenerImpl();
		mWorld.setContactListener(l);
		mSimulationRenderer.setViewport(Constants.worldw*10/2,Constants.screenh/2);
		//createControlScreen();
		createGameScreen(null);
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
	}

	public void createControlScreen() {
		// affichage infos
		createEntity(new ControlConfigurator(), 0, 0);
	}

	public void createGameScreen(Array<PlayerControlInfo> infos){
		// mapfe
		createEntity(new SimulationMap(), 0, 0);

		if(infos == null){
			createPlayer(new Hero(), Constants.worldw/2, Constants.worldh/2,
					new InputData(0, InputType.Keyboard));
		}else{
			for (PlayerControlInfo info : infos) {
				InputData d = info.getData();
				if(d != null)
					createPlayer(new Hero(), Constants.worldw/2, Constants.worldh/2, d);
			}
		}
		getPlayers().get(0).createBehavior(new FollowCam());
		
		Entity gui = createEntity(new GUI(), 0, 0);
		if(Gdx.app.getType()==ApplicationType.Android){
			gui.createBehavior(new TouchpadGUI((Hero) getPlayers().get(0)));
			gui.createBehavior(new ButtonsGUI((Hero) getPlayers().get(0)));
		}
		if(Constants.wavesActive){
			waves = (WaveController) createEntity(new WaveController(), 0, 0);
		}
		sendMessage(new SoundMessage(Sounds.theme, -1, true, false, Order.play));
	}

	
	
	@Override
	public void resize(int width, int height) {
		super.resize(width, height);
	}

	@Override
	public void dispose() {
		super.dispose();
		if(waves != null)
			waves.dispose();
	}



}
