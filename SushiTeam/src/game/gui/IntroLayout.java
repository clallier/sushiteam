package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.utils.Array;

import engine.Assets;
import engine.behavior.LayoutBehavior;
import engine.defines.EngineSounds;
import engine.defines.EngineTextures;
import engine.defines.EngineValues;
import engine.gui.PlayerControlInfo;
import engine.message.PlaySound;
import game.Constants;
import game.SimulationControllerSushiTeam;
import game.Textures;

public class IntroLayout extends LayoutBehavior {

	Image qilin, logo;
	TextButton start;
	Label version ;
	@Override
	protected void initGUI() {
		Assets a = mSimController.getSimulationRenderer().mAssets;
		NinePatchDrawable up = new NinePatchDrawable(mSimController.getSimulationRenderer().mAssets.getNinePatch(EngineTextures.defaultBtnUp));
		NinePatchDrawable down = new NinePatchDrawable(mSimController.getSimulationRenderer().mAssets.getNinePatch(EngineTextures.defaultBtnDown));
		BitmapFont fnt = mSimController.getSimulationRenderer().mAssets.getFont(EngineValues.font);
		//fnt.setScale(0.5f);
		TextButtonStyle check = new TextButtonStyle(up,down,down);
		check.font = fnt;
		
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);
		version = new Label("v"+Constants.version,s);
		try {
			qilin = new Image(a.getTexture(Textures.team));
			logo = new Image(a.getTexture(Textures.intro));
			start = new TextButton("Start", check);
			layout.add(version);
			layout.row();
			layout.add(logo).width(512).height(260).pad(32);
			layout.row();
			layout.add(qilin).width(296).height(72);
			layout.row();
			layout.add(start);
			start.addListener(new ChangeListener() {
				@Override
				public void changed(ChangeEvent event, Actor actor) {
					start();
					mSimController.sendMessage(new PlaySound(EngineSounds.button));
				}
			});
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

	public void start(){
		SimulationControllerSushiTeam c = (SimulationControllerSushiTeam) mSimController;
		if(Gdx.app.getType() == ApplicationType.Android || Gdx.app.getType() == ApplicationType.iOS){
			c.createGameScreen(new Array<PlayerControlInfo>());
		}
		c.createControlScreen();
	}
	
	float time = 1500;
	@Override
	protected void updateGUI(float dt) {
		time -= dt;
		if(time < 0){
			start();
		}
	}


}
