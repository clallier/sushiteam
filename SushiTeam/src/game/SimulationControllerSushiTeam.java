package game;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad.TouchpadStyle;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Array;

import engine.Assets;
import engine.ContactListenerImpl;
import engine.InputController.InputType;
import engine.SimulationController;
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
			getPlayers().get(0).createBehavior(FollowCam.class.getName());
			createEntity(GUI.class.getName(), 0, 0);
			//waves = createEntity(WaveController.class.getName(), 0, 0);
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
