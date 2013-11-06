package game.behavior.score;

import com.badlogic.gdx.Gdx;

public class AndroidScoreGUI extends ScoreGUI {
	
	public AndroidScoreGUI(float score, int w, int time, int combo) {
		super(score, w, time, combo);
	}

	
	@Override
	protected void initGUI() {
		super.initGUI();
	}
	
	@Override
	protected void updateGUI(float dt) {
		super.updateGUI(dt);

		if(cnt < nbchar){
			Gdx.input.setOnscreenKeyboardVisible(true);
		}
		else{
			Gdx.input.setOnscreenKeyboardVisible(false);
		}
	}
}