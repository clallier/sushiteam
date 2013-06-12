package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

import engine.Assets;
import engine.behavior.LayoutBehavior;
import engine.defines.EngineValues;
import engine.message.PlaySound;
import game.SimulationControllerSushiTeam;
import engine.defines.EngineSounds;
import engine.defines.EngineTextures;
import game.Textures;

public class IntroLayout extends LayoutBehavior {

	Image qilin, logo;
	TextButton start;

	@Override
	protected void initGUI() {
		Assets a = mSimController.getSimulationRenderer().mAssets;
		NinePatchDrawable up = new NinePatchDrawable(mSimController.getSimulationRenderer().mAssets.getNinePatch(EngineTextures.defaultBtnUp));
		NinePatchDrawable down = new NinePatchDrawable(mSimController.getSimulationRenderer().mAssets.getNinePatch(EngineTextures.defaultBtnDown));
		BitmapFont fnt = mSimController.getSimulationRenderer().mAssets.getFont(EngineValues.font);
		TextButtonStyle check = new TextButtonStyle(up,down,down);
		check.font = fnt;
		try {
			qilin = new Image(a.getTexture(Textures.team));
			logo = new Image(a.getTexture(Textures.intro));
			start = new TextButton("Start", check);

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
		c.createControlScreen();
	}

	@Override
	protected void updateGUI(float dt) {

	}


}
