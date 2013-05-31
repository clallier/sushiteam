package game.gui;

import java.io.FileNotFoundException;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Scaling;

import engine.Entity;
import engine.SimulationController;
import engine.behavior.LayoutBehavior;
import game.Constants;
import game.Textures;
import game.entity.Mob;

public class MobGUI extends LayoutBehavior{
	
	private Image lifebar;
	private Label ms;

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
			life = new TextureRegionDrawable(mSimController.mSimulationRenderer.mAssets.getTexture(Textures.moblife));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		lifebar = new Image(life);
		lifebar.setScaling(Scaling.stretch);
		ms = new Label("",new LabelStyle(mSimController.mSimulationRenderer.mAssets.getFont(Constants.font),Color.WHITE));
//		layout.add(ms);
//		layout.row();	
		layout.add(lifebar).height(2);
		
	}
	
	@Override
	protected void updateGUI(float dt) {
		float size = m.getSize().y;
		float scale = m.getScaleFactor();
		float w = size*scale*m.getDammage().getRatio()*2;
		layout.getCell(lifebar).width(w);
		layout.invalidate();
		Vector2 v = m.getBody().getPosition();
		layout.setPosition(v.x*scale,(v.y+size/2+1f)*scale);
		if(m.ms != null)
		ms.setText(mEntity.getId() + " " +m.ms.toString());
	}
}
