package game.gui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;

import engine.behavior.LayoutBehavior;
import game.behavior.WaveController;

public class WaveGUI extends LayoutBehavior{
	WaveController w;
	Actor timer;
	Actor remaining;
	Actor id;
	@Override
	protected void initGUI() {
		w = (WaveController) mEntity;
		LabelStyle s = new LabelStyle(new BitmapFont(),Color.WHITE);
		timer = new Label(" " ,s);
		layout.add(timer);
	}

	@Override
	protected void updateGUI(float dt) {
		// TODO Auto-generated method stub
	}

}
