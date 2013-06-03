package game.entity;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Textures;
import game.behavior.Acceleration;
import game.behavior.collision.Burn;

import com.badlogic.gdx.graphics.Color;

public class Flame extends Bullet{

	public Flame(float ttl,Entity src) {
		super(ttl,src);
	}

	@Override
	protected void initActions() {
		super.initActions();
		d.setSound(null);
		d.setDammage(0.2f);
		createBehavior(new Burn());
		Acceleration a = (Acceleration) createBehavior(new Acceleration());
		a.setAcc(-1.5f);
		TextureRenderer r = (TextureRenderer) setRenderer(new TextureRenderer());
		r.setTexture(Textures.oil);
		r.setColor(new Color(1,1,1,0.2f));
	}
}
