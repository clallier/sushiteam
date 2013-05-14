package game.behavior;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad.TouchpadStyle;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import engine.behavior.LayoutBehavior;
import engine.message.InputMessage;
import game.Constants;
import game.Textures;

public class TouchpadGUI extends LayoutBehavior{

	private Touchpad pad;

	@Override
	protected void initGUI() {
		TextureRegionDrawable d = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.pressed));
		TextureRegionDrawable k = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.knob));
		pad = new Touchpad(0.5f, new TouchpadStyle(d,k));
		layout.add(pad).width(Constants.screenw/5).height(Constants.screenh/5);
		layout.setPosition(Constants.screenw/10, Constants.screenh/10);
	}

	Vector2 dir = new Vector2();
	@Override
	protected void updateGUI(float dt) {
		float x = pad.getKnobPercentX();
		float y = pad.getKnobPercentY();
		Vector2 d = new Vector2(x,y);
		System.out.println("before" + d);

		if( Math.abs(d.x) >= Math.abs(d.y)){
			d.y = 0;
			d.x = Math.signum(x);
		}
		else{
			d.x = 0;
			if(y != 0)
				d.y = Math.signum(y);
		}
		if(dir.x != d.x || dir.y != d.y){
			System.out.println(d);
			mSimController.sendMessage(new InputMessage(mSimController.getPlayers().get(0).getId(),d, false, false));
		}
		dir = d;

	}

}
