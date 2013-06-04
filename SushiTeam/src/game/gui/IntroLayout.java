package game.gui;

import java.io.FileNotFoundException;

import javax.swing.text.html.ImageView;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener.ChangeEvent;

import engine.Assets;
import engine.behavior.LayoutBehavior;
import engine.message.SoundMessage;
import game.Constants;
import game.SimulationControllerSushiTeam;
import game.Sounds;
import game.Textures;

public class IntroLayout extends LayoutBehavior {

	Image left;
	Image right;
	Image logo;
	TextButton start;

	@Override
	protected void initGUI() {
		Assets a = mSimController.mSimulationRenderer.mAssets;
		NinePatchDrawable up = new NinePatchDrawable(mSimController.mSimulationRenderer.mAssets.getNinePatch(Textures.valid));
		NinePatchDrawable down = new NinePatchDrawable(mSimController.mSimulationRenderer.mAssets.getNinePatch(Textures.pressed));
		BitmapFont fnt = mSimController.mSimulationRenderer.mAssets.getFont(Constants.font);
		TextButtonStyle check = new TextButtonStyle(up,down,down);
		check.font = fnt;
		try {
			left = new Image(a.getTexture(Textures.Hush));
			right = new Image(a.getTexture(Textures.godjam));
			logo = new Image(a.getTexture(Textures.logo));
			start = new TextButton("Start", check);

			layout.add(left).width(64).height(128);
			layout.add(logo).width(256).height(256).pad(32);
			layout.add(right).width(64).height(128);
			layout.row();
			layout.add(start).colspan(3);
			start.addListener(new ChangeListener() {
				@Override
				public void changed(ChangeEvent event, Actor actor) {
					start();
					mSimController.sendMessage(new SoundMessage(Sounds.button));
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
