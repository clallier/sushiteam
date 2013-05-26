package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

import engine.behavior.LayoutBehavior;
import game.Constants;
import game.Textures;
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

		try {
			layout.setBackground(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.valid));
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		}
		timer = new Label(" " ,s);
		fps = new Label(" " ,s);
		id = new Label(" ", s);
		remaining = new Label(" ", s);
		score = new Label(" " ,s);
		chainText = new Label ("chain power : x",s);
		chainScore = new Label(" ", s);
		layout.add(id).pad(5);
		layout.add(remaining).pad(5);
		layout.add(timer).pad(5);
		layout.row();
		layout.add(score);
		Table combo = new Table();
		combo.add(chainText);
		combo.add(chainScore).left();
		layout.add(combo).colspan(2);
		
		layout.setSize(Constants.screenw/2 , Constants.screenh/10);
		layout.setPosition(-Constants.screenw/4, Constants.screenh/2-Constants.screenh/10);
		layout.center();
	}
	
	@Override
	protected void updateGUI(float dt) {
		int t = (int) dt;
		int f = (int) (1000/dt);
		String s =  t + "ms | " + f + "fps";
		fps.setText(s);
		timer.setText((int)(w.getTimeUntilNextWave()/1000)+"s ");
		score.setText((int)(w.gameScore) + "pts");
		updateChainScore();
		id.setText("wave " + (w.getWaveId()-1)+" ");
		remaining.setText(" mobs remaining : "+ w.getRemaining());
	}

	protected void updateChainScore() {
		float chainModif = w.getChainModifier();
		chainScore.setText(""+(int)chainModif);
		chainScore.setFontScale(0.5f+(chainModif/10f));
	}

}
