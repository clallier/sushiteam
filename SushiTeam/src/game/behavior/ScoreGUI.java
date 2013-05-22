package game.behavior;

import java.io.FileNotFoundException;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.Align;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import engine.behavior.LayoutBehavior;
import game.Constants;
import game.SimulationControllerSushiTeam;
import game.Textures;

public class ScoreGUI extends LayoutBehavior{
	float score;
	int wave, boss;
	Label end ;
	Label end2 ;

	Label scoreLabel ;
	Button restart;

	public ScoreGUI(float score,int w,int bossKill){ //TODO Put info somewhere else
		this.score = score;
		this.wave = w;
		this.boss = bossKill;
	}

	@Override
	protected void initGUI() {
		BitmapFont fnt = mSimController.mSimulationRenderer.mAssets.getFont(Constants.font);
		LabelStyle s = new LabelStyle(fnt,Color.WHITE);
		scoreLabel = new Label(score + " pts." ,s);
		end = new Label("The last of the Lonestars has fallen. Vegan will now thrive...",s);
		end2 = new Label("Or be killed by frenzied mecharrots, their sensors are quite buggy!",s);
		end.setFontScale(1.5f);
		end2.setFontScale(1f);
		end.setAlignment(Align.center);
		end2.setAlignment(Align.center);

		TextureRegionDrawable up = null;
		TextureRegionDrawable down = null;
		try {
			up = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.valid));
			down = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.pressed));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		layout.setPosition(Constants.viewportw/2, Constants.viewporth/2);
		TextButtonStyle st = new TextButton.TextButtonStyle(up,down,up);
		st.font = fnt;
		restart = new TextButton("Restart",st);
		layout.add(scoreLabel);
		layout.row();
		layout.add(end);
		layout.row();
		layout.add(end2);
		layout.row();
		layout.add(restart).width(Constants.screenw/8).height(Constants.screenh/8);
	}

	@Override
	protected void updateGUI(float dt) {
		if(restart.isPressed()){
			SimulationControllerSushiTeam s = (SimulationControllerSushiTeam) mSimController;
			s.removeEntity(mEntity.getId());
			s.restart();
		}
	}

}
