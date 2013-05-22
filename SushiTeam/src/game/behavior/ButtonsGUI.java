package game.behavior;

import java.io.FileNotFoundException;

import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import engine.behavior.LayoutBehavior;
import game.Constants;
import game.Textures;
import game.entity.Hero;

public class ButtonsGUI extends LayoutBehavior{

	Hero hero;
	public Button Ab;
	public Button Bb;

	public ButtonsGUI(Hero hero){
		this.hero = hero;
	}

	@Override
	protected void initGUI() {
		try {
			TextureRegionDrawable up = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.valid));
			TextureRegionDrawable down;
			down = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.pressed));
			layout.setPosition(Constants.viewportw-Constants.viewporth/5, Constants.viewporth/10);
			Bb = new Button(new Button.ButtonStyle(up,down,up));
			Ab = new Button(new Button.ButtonStyle(up,down,up));
			layout.add(Bb).width(Constants.viewportw/10).height(Constants.viewportw/10);
			layout.add(Ab).width(Constants.viewportw/10).height(Constants.viewportw/10);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void updateGUI(float dt) {
		hero.setAB(Ab.isPressed(),Bb.isPressed());

	}
}
