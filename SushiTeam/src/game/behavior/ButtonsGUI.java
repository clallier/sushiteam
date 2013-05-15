package game.behavior;

import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import engine.behavior.LayoutBehavior;
import game.Constants;
import game.Textures;
import game.entity.SimulationMap;

public class ButtonsGUI extends LayoutBehavior{

	SimulationMap map;
	public Button Ab;
	public Button Bb;

	public ButtonsGUI(SimulationMap map){
		this.map = map;
	}

	@Override
	protected void initGUI() {
		TextureRegionDrawable up = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.valid));
		TextureRegionDrawable down = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.pressed));

		layout.setPosition(Constants.screenw-Constants.screenh/5, Constants.screenh/10);
		Bb = new Button(new Button.ButtonStyle(up,down,up));
		Ab = new Button(new Button.ButtonStyle(up,down,up));
		layout.add(Bb).width(Constants.screenw/10).height(Constants.screenw/10);
		layout.add(Ab).width(Constants.screenw/10).height(Constants.screenw/10);
	}

	@Override
	protected void updateGUI(float dt) {
		map.setAB(Ab.isPressed(),Bb.isPressed());

	}
}
