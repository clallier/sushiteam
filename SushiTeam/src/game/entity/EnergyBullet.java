package game.entity;

import engine.behavior.TextureRenderer;
import game.Textures;

public class EnergyBullet extends Bullet{

	public EnergyBullet(float ttl) {
		super(ttl);
	}

	private float dec=0.95f;
	private float frac = 1;
	float dam = 0.5f;
	@Override
	protected void initActions() {
		super.initActions();
		((TextureRenderer) getRenderer()).setTexture(Textures.laser);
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
		d.setDammage(dam*frac);
	}
	
}
