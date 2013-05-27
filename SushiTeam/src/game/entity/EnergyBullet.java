package game.entity;

import game.Textures;

public class EnergyBullet extends Bullet{

	private float dec=0.95f;
	private float frac = 1;
	float dam = 0.5f;
	@Override
	protected void initActions() {
		super.initActions();
		r.setTexture(Textures.laser);
	}

	@Override
	protected float getDammage() {
		return dam;
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		frac -= dec*dTime/1000;
		d.setDammage(dam*frac);
	}
	
}
