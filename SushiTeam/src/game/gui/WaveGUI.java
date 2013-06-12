package game.gui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

import engine.behavior.LayoutBehavior;
import engine.defines.EngineValues;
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
		BitmapFont fnt = mSimController.getSimulationRenderer().mAssets.getFont(EngineValues.font);
		fnt.setScale(0.5f);
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);

		layout.setBackground(new NinePatchDrawable(mSimController.getAssets().getNinePatch(Textures.heroBg)));
		layout.setColor(Color.BLACK);
		timer = new Label(" " ,s);
		fps = new Label(" " ,s);
		id = new Label(" ", s);
		remaining = new Label(" ", s);
		score = new Label(" " ,s);
		chainText = new Label ("c : x",s);
		chainScore = new Label(" ", s);
		
		layout.add(id).left();
		layout.row();
		layout.add(timer).left();
		layout.row();
		layout.add(score).left();
		layout.row();
		Table combo = new Table();
		combo.add(chainText).left();
		combo.add(chainScore).left();
		layout.add(combo).left();
		
		layout.setSize(EngineValues.screenh/7 , EngineValues.screenh/7);
		layout.setPosition(-EngineValues.screenw/2, EngineValues.screenh/2-EngineValues.screenh/4 );
		layout.left();
	}
	
	@Override
	protected void updateGUI(float dt) {
		int t = (int) dt;
		int f = (int) (1000/dt);
		String s =  t + "ms | " + f + "fps";
		fps.setText(s);
		timer.setText("t : " +(int)(w.getTimeUntilNextWave()/1000)+"s ");
		score.setText("p : "+(int)(w.gameScore) );
		updateChainScore();
		id.setText("w : " + (w.getWaveId())+" ");
		remaining.setText(" mobs remaining : "+ w.getRemaining());
	}

	protected void updateChainScore() {
		float chainModif = w.getChainModifier();
		chainScore.setText(""+(int)chainModif);
		chainScore.setFontScale(0.5f+(chainModif/50f));
	}

}
