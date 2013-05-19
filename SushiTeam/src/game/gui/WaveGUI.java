package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import engine.behavior.LayoutBehavior;
import game.Constants;
import game.behavior.WaveController;

public class WaveGUI extends LayoutBehavior{
	WaveController w;
	Label fps;
	Label timer;
	Label remaining;
	Label id;
	@Override
	protected void initGUI() {
		w = (WaveController) mEntity;
		
		BitmapFont fnt = mSimController.mSimulationRenderer.mAssets.getFont(Constants.font);
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);

		layout.setPosition(Constants.screenw/2, Constants.screenh-40);
		timer = new Label(" " ,s);
		fps = new Label(" " ,s);
		id = new Label(" ", s);
		remaining = new Label(" ", s);
		layout.add(fps);
		layout.row();
		layout.add(id);
		layout.row();
		layout.add(timer);
		layout.row();
		layout.add(remaining);
		try {
			layout.setBackground(new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture("default")));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

	
	@Override
	protected void updateGUI(float dt) {
		int t = (int) dt;
		int f = (int) (1000/dt);
		String s =  t + "ms | " + f + "fps";
		fps.setText(s);
		timer.setText((int)(w.timeLimit/1000)+"s ");
		id.setText("wave " + (w.getWaveId()-1));
		remaining.setText(w.getRemaining() + " mobs remaining");
	}

}
