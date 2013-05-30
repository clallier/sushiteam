package game.entity;

import com.badlogic.gdx.math.Vector2;

import engine.Entity;
import engine.behavior.TextureRenderer;
import game.Textures;
import game.behavior.Temporary;

public class Particle extends Entity{

	protected float ttl;
	private Temporary tmp;

	public Particle(float s, float ttl) {
		setmScale(new Vector2(s,s));
		this.ttl = ttl;
	}
	
	public Particle(float ttl) {
		setmScale(new Vector2(1,1));
		this.ttl = ttl;
	}

	@Override
	protected void initFixture() {
		
	}
	
	@Override
	public void destroy() {
		mSimController.removeParticle(getId());
	}
	
	public void setTTL(float ttl){
		this.ttl = ttl;
		if(tmp != null)
			tmp.setTimer(ttl);
		else
			tmp = (Temporary)createBehavior(new Temporary(ttl));
	}
	
	@Override
	protected void initActions() {
		super.initActions();
		TextureRenderer t = (TextureRenderer) setRenderer(new TextureRenderer());
		t.setTexture(Textures.particle);
		if(ttl > 0)
			tmp = (Temporary)createBehavior(new Temporary(ttl));
	}

}
