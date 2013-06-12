package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Scaling;

import engine.SimulationController;
import engine.behavior.LayoutBehavior;
import engine.defines.EngineValues;
import engine.entity.Entity;
import game.Textures;
import game.entity.Mob;

public class MobGUI extends LayoutBehavior{
	
	private Image lifebar;
	protected Label ms;
	private Label lifedebug;
	private Mob m;
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		m = (Mob) mEntity;
	}
	
	@Override
	protected void initGUI() {
		relative = false;
		TextureRegionDrawable life = null;
		try {
			life = new TextureRegionDrawable(mSimController.getSimulationRenderer().mAssets.getTexture(Textures.moblife));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		lifebar = new Image(life);
		lifebar.setScaling(Scaling.stretch);
		lifedebug = new Label("",new LabelStyle(mSimController.getSimulationRenderer().mAssets.getFont(EngineValues.font),Color.WHITE));
		ms = new Label("",new LabelStyle(mSimController.getSimulationRenderer().mAssets.getFont(EngineValues.font),Color.WHITE));
		lifedebug.setFontScale(0.4f);
		layout.add(lifebar).height(2);
		
	}
	
	@Override
	protected void updateGUI(float dt) {
		float size = m.getSize().y;
		float scale = m.getScaleFactor();
		float w = size*scale*m.getDammage().getRatio();
		lifedebug.setText(""+(int)m.getDammage().getPV());
		layout.getCell(lifebar).width(w);
		layout.invalidate();
		Vector2 v = m.getBody().getPosition();
		layout.setPosition(v.x*scale,(v.y+size/2+1f)*scale);

	}
}
