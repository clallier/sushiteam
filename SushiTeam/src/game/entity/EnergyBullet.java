package game.entity;

import game.Textures;

public class EnergyBullet extends Bullet{

	@Override
	protected void initActions() {
		super.initActions();
		r.setTexture(Textures.laser);
	}

	@Override
	protected float getDammage() {
		return 0.1f;
	}
	
}
