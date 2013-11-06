package game.gui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

import engine.SimulationController;
import engine.behavior.LayoutBehavior;
import engine.defines.EngineSounds;
import engine.defines.EngineTextures;
import engine.defines.EngineValues;
import engine.message.PlaySound;
import game.Constants;
import game.SimulationControllerSushiTeam;
import game.Textures;

public class IntroLayout extends LayoutBehavior {

	Image qilin, logo;
	TextButton start;
	Label version, music;
	@Override
	protected void initGUI() {
		Skin skin = mSimController.getSimulationRenderer().getSkin();
		NinePatchDrawable up = (NinePatchDrawable) skin.getDrawable(EngineTextures.defaultBtnUp);
		NinePatchDrawable down = (NinePatchDrawable) skin.getDrawable(EngineTextures.defaultBtnDown);
		BitmapFont fnt = skin.getFont(EngineValues.font);
		//fnt.setScale(0.5f);
		TextButtonStyle check = new TextButtonStyle(up,down,down, fnt);
		
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);
		version = new Label("v"+Constants.version,s);
		music = new Label("Music: RoccoW-\"Break a Leg\"",s);
		qilin = new Image(skin.getRegion(Textures.team));
		logo = new Image(skin.getRegion(Textures.intro));
		start = new TextButton("Start", check);
		layout.add(version);
		layout.row();
		layout.add(logo).width(512).height(260).pad(16);
		layout.row();
		layout.add(qilin).width(296).height(72);
		layout.row();
		layout.add(music);
		layout.row();
		layout.add(start);
		start.addListener(new ChangeListener() {
			@Override
			public void changed(ChangeEvent event, Actor actor) {
				start();
				mSimController.sendMessage(new PlaySound(EngineSounds.button));
			}
		});
	}

	public void start(){
		SimulationControllerSushiTeam c = (SimulationControllerSushiTeam) mSimController;
		if(SimulationController.isMobileDevice()){
			c.createGameScreen(null);
		}else
			c.createControlScreen();
	}
	
	float time = Constants.screenTTL;
	@Override
	protected void updateGUI(float dt) {
		time -= dt;
		if(time < 0){
			start();
		}
	}


}
