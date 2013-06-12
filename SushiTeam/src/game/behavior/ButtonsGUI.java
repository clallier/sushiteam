package game.behavior;

import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

import engine.behavior.LayoutBehavior;
import engine.defines.EngineTextures;
import engine.defines.EngineValues;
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
		float w = EngineValues.viewportW, h = EngineValues.viewportH;
		NinePatchDrawable up = new NinePatchDrawable(mSimController.getSimulationRenderer().mAssets.getNinePatch(EngineTextures.defaultBtnUp));
		NinePatchDrawable down = new NinePatchDrawable(mSimController.getSimulationRenderer().mAssets.getNinePatch(EngineTextures.defaultBtnDown));
		layout.setPosition(w-h/5, h/10);
		Bb = new Button(new Button.ButtonStyle(up,down,up));
		Ab = new Button(new Button.ButtonStyle(up,down,up));
		layout.add(Bb).width(w/10).height(w/10);
		layout.add(Ab).width(w/10).height(w/10);
	}

	@Override
	protected void updateGUI(float dt) {
		hero.setAB(Ab.isPressed(),Bb.isPressed());

	}
}
