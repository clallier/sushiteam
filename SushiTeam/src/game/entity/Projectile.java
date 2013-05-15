package game.entity;

import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Constants;
import game.Textures;
import game.behavior.collision.Dammage;

public abstract class Projectile extends Entity{
	protected Dammage d;

	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.def);
		d = (Dammage) createBehavior(new Dammage());
		d.setDammage(getDammage());
	}
	
	@Override
	protected Vector2 initSize() {
		return new Vector2(0.2f,0.2f);
	}
	
	
	@Override
	protected void initBody(Vector2 pos) {
		super.initBody(pos);
		setmScale(Constants.baseScale);
	}
	

	protected abstract float getDammage();	
	
}
