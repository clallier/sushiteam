package game.behavior;

import java.io.FileNotFoundException;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad.TouchpadStyle;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import engine.behavior.LayoutBehavior;
import engine.defines.EngineTextures;
import engine.defines.EngineValues;
import game.Textures;
import game.entity.Hero;

public class TouchpadGUI extends LayoutBehavior{
	Hero hero;
	private Touchpad pad;

	public TouchpadGUI(Hero h){
		this.hero = h;
	}

	@Override
	protected void initGUI() {
		TextureRegionDrawable d;
		try {
			float w = EngineValues.viewportW, h = EngineValues.viewportH;
			d = new TextureRegionDrawable(mSimController.getSimulationRenderer().mAssets.getTexture(EngineTextures.defaultBtnDown));
			TextureRegionDrawable k = new TextureRegionDrawable(mSimController.getSimulationRenderer().mAssets.getTexture(Textures.knob));
			pad = new Touchpad(0.5f, new TouchpadStyle(d,k));
			layout.add(pad).width(w/5).height(h/5);
			layout.setPosition(w/8, h/5);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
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
		hero.setDir(d);

	}

}
