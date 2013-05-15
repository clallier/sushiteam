package game.behavior;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad.TouchpadStyle;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import engine.behavior.LayoutBehavior;
import game.Constants;
import game.Textures;
import game.entity.SimulationMap;

public class TouchpadGUI extends LayoutBehavior{
	SimulationMap map;
	private Touchpad pad;
	
	public TouchpadGUI(SimulationMap map){
		this.map = map;
	}

	@Override
	protected void initGUI() {
		TextureRegionDrawable d = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.pressed));
		TextureRegionDrawable k = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.knob));
		pad = new Touchpad(0.5f, new TouchpadStyle(d,k));
		layout.add(pad).width(Constants.screenh/5).height(Constants.screenh/5);
		layout.setPosition(Constants.screenw/8, Constants.screenh/5);
	}

	@Override
	protected void updateGUI(float dt) {
		float x = pad.getKnobPercentX();
		float y = pad.getKnobPercentY();
		Vector2 d = new Vector2(x,y);

		if( Math.abs(d.x) >= Math.abs(d.y)){
			d.y = 0;
			d.x = Math.signum(x);
		}
		else{
			d.x = 0;
			if(y != 0)
				d.y = Math.signum(y);
		}
		map.setDir(d);

	}

}
