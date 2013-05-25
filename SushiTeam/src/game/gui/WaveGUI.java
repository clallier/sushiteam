package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import engine.behavior.LayoutBehavior;
import game.Constants;
import game.entity.WaveController;

public class WaveGUI extends LayoutBehavior{
	WaveController w;
	Label fps;
	Label timer;
	Label score, chainText, chainScore;
	Label remaining;
	Label id;
	
	@Override
	protected void initGUI() {
		w = (WaveController) mEntity;
		BitmapFont fnt = mSimController.mSimulationRenderer.mAssets.getFont(Constants.font);
		fnt.setScale(0.5f);
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);

		layout.setPosition(Constants.viewportw/2, Constants.viewporth-40);
		timer = new Label(" " ,s);
		fps = new Label(" " ,s);
		id = new Label(" ", s);
		remaining = new Label(" ", s);
		score = new Label(" " ,s);
		chainText = new Label ("chain power : x",s);
		chainScore = new Label(" ", s);
		layout.add(id).pad(5);
		layout.add(remaining);
		layout.row();
		layout.add(timer).pad(5);
		layout.add(score).pad(5);
		layout.add(chainText);
		layout.add(chainScore);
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
		timer.setText((int)(w.getTimeUntilNextWave()/1000)+"s |");
		score.setText((int)(w.gameScore) + "pts");
		updateChainScore();
		id.setText("wave :  " + (w.getWaveId()-1) + "|");
		remaining.setText(" mobs remaining : "+ w.getRemaining());
	}

	protected void updateChainScore() {
		float chainModif = w.getChainModifier();
		chainScore.setText(""+(int)chainModif);
		chainScore.setFontScale(0.5f+(chainModif/10f));
	}

}
