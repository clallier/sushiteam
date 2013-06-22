package game.behavior.score;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.TextInputListener;

public class AndroidScoreGUI extends ScoreGUI {
	TextInputListener listener;
	
	public AndroidScoreGUI(float score, int w, int time, int combo) {
		super(score, w, time, combo);
	}

	
	@Override
	protected void initGUI() {
		super.initGUI();
	
//		listener = new TextInputListener() {
//
//			@Override
//			public void input(String text) {
//				setName(text);
//			}
//
//			@Override
//			public void canceled() {
//				setName("___");
//			}
//		};
//
//		Gdx.input.getTextInput(listener, "Enter your name (3 characters)", "");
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