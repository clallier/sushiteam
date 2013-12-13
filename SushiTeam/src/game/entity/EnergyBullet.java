package game.entity;

import engine.entity.Entity;
import game.constants.Textures;

public class EnergyBullet extends Bullet{

	public EnergyBullet(float ttl,Entity src) {
		super(ttl,src);
	}

	private float dec=0.4f;
	private float frac = 1;
	float dam = 0.7f;
	@Override
	protected void initActions() {
		super.initActions();
		renderer.setTexture(Textures.laser);
	}

	@Override
	protected float getDammage() {
		return dam;
	}
	
	@Override
	public void update(float dTime) {
		super.update(dTime);
		frac -= dec*dTime/1000;
		if(frac < 0)
			frac = 0;
		dammage.setDammage(dam*frac);
	}
	
}
