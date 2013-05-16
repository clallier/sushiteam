package game.gui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.Align;
import com.badlogic.gdx.utils.Scaling;

import engine.Entity;
import engine.SimulationController;
import engine.behavior.LayoutBehavior;
import game.entity.Mob;

public class MobGUI extends LayoutBehavior{
	
	private Image lifebar;
	private Mob m;
	
	@Override
	public void init(Entity entity, SimulationController simController) {
		super.init(entity, simController);
		relative = false;
		m = (Mob) mEntity;
	}
	
	@Override
	protected void initGUI() {
		TextureRegion life = new TextureRegion(new Texture(Gdx.files.internal("data/texture/valid.png")));
		lifebar = new Image(life);
		lifebar.setScaling(Scaling.stretch);
		layout.add(lifebar).height(5).align(Align.left);
	}
	
	@Override
	protected void updateGUI(float dt) {
		float size = m.getSize().x;
		float scale = m.getScaleFactor();
		float w = size*scale*m.getDammage().getRatio()*2;
		layout.getCell(lifebar).width(w);
		layout.invalidate();
		Vector2 v = m.getBody().getPosition();
		layout.setPosition(v.x*scale,(v.y+size/2+1f)*scale);
	}
}
