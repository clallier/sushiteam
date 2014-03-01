package game.gui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Scaling;

import engine.SimulationController;
import engine.behavior.LayoutBehavior;
import engine.defines.EngineValues;
import engine.entity.Entity;
import game.behavior.Dammageable;
import game.constants.Textures;

public class MobGUI extends LayoutBehavior{
	
	private Image lifebar;
	private Label lifedebug;
	private Entity m;
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		m = mEntity;
	}
	
	@Override
	protected void initGUI() {
		relative = false;
		Skin skin = mSimController.getSimulationRenderer().getSkin();
		lifebar = new Image(skin.getDrawable(Textures.moblife));
		lifebar.setScaling(Scaling.stretch);
		lifedebug = new Label("",skin, EngineValues.font,Color.WHITE);
		lifedebug.setFontScale(0.4f);
		layout.add(lifebar).height(2);
	}
	
	@Override
	protected void updateGUI(float dt) {
		Array<Dammageable> d = m.getBehaviours(Dammageable.class);
		
		if(d.size != 1) return;
		
		float size = m.getSize().y;
		float scale = m.getScaleFactor();
		float w = size*scale*d.get(0).getRatio();
		lifedebug.setText(""+(int)d.get(0).getPV());
		layout.getCell(lifebar).width(w);
		layout.invalidate();
		Vector2 v = m.getAbsolutePosition();
		layout.setPosition(v.x*scale,(v.y+size/2+1f)*scale);

	}
	
	@Override
	public void dispose() {
		super.dispose();
		lifebar.remove();
		lifebar = null;
		lifedebug.remove();
		lifedebug = null;
	}
}
