package game.entity;

import com.badlogic.gdx.graphics.Color;

import engine.behavior.tools.Acceleration;
import engine.entity.Entity;
import game.Textures;
import game.behavior.collision.Burn;

public class Flame extends Bullet{

	public Flame(float ttl,Entity src) {
		super(ttl,src);
	}

	@Override
	protected void initActions() {
		super.initActions();
		dammage.setSound(null);
		dammage.setDammage(0.2f);
		createBehavior(new Burn());
		Acceleration a = (Acceleration) createBehavior(new Acceleration());
		a.setAcc(-1.5f);
		renderer.setTexture(Textures.oil);
		renderer.setColor(new Color(1,1,1,0.2f));
	}
}
