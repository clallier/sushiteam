package game.entity;

import engine.behavior.tools.Acceleration;
import engine.entity.Entity;
import game.behavior.collision.Burn;
import game.constants.Textures;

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
	}
}
